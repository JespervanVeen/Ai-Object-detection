import argparse
from pathlib import Path

import cv2
import torch


def load_yolo_model():
    """Laad het YOLO-model dat de objecten herkent."""
    return torch.hub.load("ultralytics/yolov5", "yolov5s", pretrained=True)


def detect_and_save(model, image_path, output_path):
    """Zoek objecten op de foto en sla de foto met vakken op."""
    frame = cv2.imread(str(image_path))
    if frame is None:
        raise ValueError(f"Afbeelding kan niet worden gelezen: {image_path}")

    image_rgb = cv2.cvtColor(frame, cv2.COLOR_BGR2RGB)
    results = model(image_rgb)
    detections = results.pandas().xyxy[0]

    for _, detection in detections.iterrows():
        x1 = int(detection["xmin"])
        y1 = int(detection["ymin"])
        x2 = int(detection["xmax"])
        y2 = int(detection["ymax"])
        label = f"{detection['name']} {detection['confidence']:.2f}"

        cv2.rectangle(frame, (x1, y1), (x2, y2), (0, 255, 0), 2)
        cv2.putText(
            frame,
            label,
            (x1, max(y1 - 10, 0)),
            cv2.FONT_HERSHEY_SIMPLEX,
            0.6,
            (0, 255, 0),
            2,
        )

    output_path.parent.mkdir(parents=True, exist_ok=True)
    if not cv2.imwrite(str(output_path), frame):
        raise RuntimeError(f"Detectieafbeelding kan niet worden opgeslagen: {output_path}")


def main():
    parser = argparse.ArgumentParser(
        description="Detecteer objecten in een afbeelding met YOLOv5."
    )
    parser.add_argument("image", type=Path, help="Pad naar de invoerafbeelding")
    parser.add_argument("output", type=Path, help="Pad voor de afbeelding met detecties")
    arguments = parser.parse_args()

    if not arguments.image.is_file():
        parser.error(f"Invoerafbeelding bestaat niet: {arguments.image}")

    model = load_yolo_model()
    detect_and_save(model, arguments.image, arguments.output)


if __name__ == "__main__":
    main()

import { useState } from "react";
import "./App.css";

function App() {
  const [image, setImage] = useState(null);
  const [selectedFile, setSelectedFile] = useState(null);
  const [width, setWidth] = useState(0);
  const [height, setHeight] = useState(0);
  const [status, setStatus] = useState("");
  const [processedImage, setProcessedImage] = useState(null);
  const [brightness, setBrightness] = useState(0);
  const [contrast, setContrast] = useState(0);
  const [zoomFactor, setZoomFactor] = useState(2);
  const [overlayFile, setOverlayFile] = useState(null);
  const [detectedShape, setDetectedShape] = useState("");
  const handleImageUpload = (event) => {
  const file = event.target.files[0];

  if (file) {
    setSelectedFile(file);
    const imageUrl = URL.createObjectURL(file);

    setImage(imageUrl);

    const img = new Image();

    img.onload = () => {
      setWidth(img.width);
      setHeight(img.height);
    };

    img.src = imageUrl;
  }
};
const handleGrayscale = async () => {
  setDetectedShape("");
  if (!selectedFile) {
    setStatus("Please upload an image first");
    return;
  }

  const formData = new FormData();

  formData.append("image", selectedFile);

  try {

    const response = await fetch(
      "http://localhost:8080/api/image/grayscale",
      {
        method: "POST",
        body: formData
      }
    );

    const data = await response.json();

    setStatus(data.message);
    setProcessedImage(
  "http://localhost:8080/outputs/grayscale_output.png?t=" +
  Date.now()
);

  } catch (error) {

    setStatus("Error connecting to backend");
  }
};
const handleBlur = async () => {
  setDetectedShape("");
  if (!selectedFile) {
    setStatus("Please upload an image first");
    return;
  }

  const formData = new FormData();

  formData.append("image", selectedFile);

  try {

    const response = await fetch(
      "http://localhost:8080/api/image/blur",
      {
        method: "POST",
        body: formData
      }
    );

    const data = await response.json();

    setStatus(data.message);

    setProcessedImage(
      "http://localhost:8080/outputs/blur_output.png?t=" +
      Date.now()
    );

  } catch (error) {

    setStatus("Error connecting to backend");
  }
};
const handleSharpen = async () => {
  setDetectedShape("");
  if (!selectedFile) {
    setStatus("Please upload an image first");
    return;
  }

  const formData = new FormData();

  formData.append("image", selectedFile);

  try {

    const response = await fetch(
      "http://localhost:8080/api/image/sharpen",
      {
        method: "POST",
        body: formData
      }
    );

    const data = await response.json();

    setStatus(data.message);

    setProcessedImage(
      "http://localhost:8080/outputs/sharpen_output.png?t=" +
      Date.now()
    );

  } catch (error) {

    setStatus("Error connecting to backend");
  }
};
const handleRotate = async () => {
  setDetectedShape("");
  if (!selectedFile) {
    setStatus("Please upload an image first");
    return;
  }

  const formData = new FormData();

  formData.append("image", selectedFile);

  try {

    const response = await fetch(
      "http://localhost:8080/api/image/rotate",
      {
        method: "POST",
        body: formData
      }
    );

    const data = await response.json();

    setStatus(data.message);

    setProcessedImage(
      "http://localhost:8080/outputs/rotated_output.png?t=" +
      Date.now()
    );

  } catch (error) {

    setStatus("Error connecting to backend");
  }
};
const handleFlipHorizontal = async () => {
  setDetectedShape("");
  if (!selectedFile) {
    setStatus("Please upload an image first");
    return;
  }

  const formData = new FormData();

  formData.append("image", selectedFile);

  try {

    const response = await fetch(
      "http://localhost:8080/api/image/flip-horizontal",
      {
        method: "POST",
        body: formData
      }
    );

    const data = await response.json();

    setStatus(data.message);

    setProcessedImage(
      "http://localhost:8080/outputs/horizontal_flip_output.png?t=" +
      Date.now()
    );

  } catch (error) {

    setStatus("Error connecting to backend");
  }
};
const handleFlipVertical = async () => {
  setDetectedShape("");
  if (!selectedFile) {
    setStatus("Please upload an image first");
    return;
  }

  const formData = new FormData();

  formData.append("image", selectedFile);

  try {

    const response = await fetch(
      "http://localhost:8080/api/image/flip-vertical",
      {
        method: "POST",
        body: formData
      }
    );

    const data = await response.json();

    setStatus(data.message);

    setProcessedImage(
      "http://localhost:8080/outputs/vertical_flip_output.png?t=" +
      Date.now()
    );

  } catch (error) {

    setStatus("Error connecting to backend");
  }
};
const handleBrightness = async () => {
  setDetectedShape("");
  if (!selectedFile) {
    setStatus("Please upload an image first");
    return;
  }

  const formData = new FormData();

  formData.append("image", selectedFile);
  formData.append("brightness", brightness);

  try {

    const response = await fetch(
      "http://localhost:8080/api/image/brightness",
      {
        method: "POST",
        body: formData
      }
    );

    const data = await response.json();

    setStatus(data.message);

    setProcessedImage(
      "http://localhost:8080/outputs/brightness_output.png?t=" +
      Date.now()
    );

  } catch (error) {

    setStatus("Error connecting to backend");
  }
};
const handleContrast = async () => {
  setDetectedShape("");
  if (!selectedFile) {
    setStatus("Please upload an image first");
    return;
  }

  const formData = new FormData();

  formData.append("image", selectedFile);
  formData.append("contrast", contrast);

  try {

    const response = await fetch(
      "http://localhost:8080/api/image/contrast",
      {
        method: "POST",
        body: formData
      }
    );

    const data = await response.json();

    setStatus(data.message);

    setProcessedImage(
      "http://localhost:8080/outputs/contrast_output.png?t=" +
      Date.now()
    );

  } catch (error) {

    setStatus("Error connecting to backend");
  }
};
const handleDownload = async () => {
  setDetectedShape("");
  if (!processedImage) {
    setStatus("No processed image available");
    return;
  }

  try {

    const response = await fetch(processedImage);

    const blob = await response.blob();

    const url = window.URL.createObjectURL(blob);

    const link = document.createElement("a");

    link.href = url;
    link.download = "processed_image.png";

    document.body.appendChild(link);

    link.click();

    document.body.removeChild(link);

    window.URL.revokeObjectURL(url);

  } catch (error) {

    setStatus("Download failed");
  }
};
const handleZoomIn = async () => {
  setDetectedShape("");
  if (!selectedFile) {
    setStatus("Please upload an image first");
    return;
  }

  const formData = new FormData();

  formData.append("image", selectedFile);
  formData.append("factor", zoomFactor);

  try {

    const response = await fetch(
      "http://localhost:8080/api/image/zoom-in",
      {
        method: "POST",
        body: formData
      }
    );

    const data = await response.json();

    setStatus(data.message);

    setProcessedImage(
      "http://localhost:8080/outputs/zoom_in_output.png?t=" +
      Date.now()
    );

  } catch (error) {

    setStatus("Error connecting to backend");
  }
};
const handleZoomOut = async () => {
  setDetectedShape("");
  if (!selectedFile) {
    setStatus("Please upload an image first");
    return;
  }

  const formData = new FormData();

  formData.append("image", selectedFile);
  formData.append("factor", zoomFactor);

  try {

    const response = await fetch(
      "http://localhost:8080/api/image/zoom-out",
      {
        method: "POST",
        body: formData
      }
    );

    const data = await response.json();

    setStatus(data.message);

    setProcessedImage(
      "http://localhost:8080/outputs/zoom_out_output.png?t=" +
      Date.now()
    );

  } catch (error) {

    setStatus("Error connecting to backend");
  }
};
const handleLayer = async () => {
  setDetectedShape("");
  if (!selectedFile || !overlayFile) {

    setStatus(
      "Please upload both images first"
    );

    return;
  }

  const formData = new FormData();

  formData.append("image1", selectedFile);
  formData.append("image2", overlayFile);

  try {

    const response = await fetch(
      "http://localhost:8080/api/image/layer",
      {
        method: "POST",
        body: formData
      }
    );

    const data = await response.json();

    setStatus(data.message);

    setProcessedImage(
      "http://localhost:8080/outputs/layered_output.png?t=" +
      Date.now()
    );

  } catch (error) {

    setStatus("Error connecting to backend");
  }
};
const handleBackgroundRemoval = async () => {
  setDetectedShape("");
  if (!selectedFile) {

    setStatus("Please upload an image first");
    return;
  }

  const formData = new FormData();

  formData.append("image", selectedFile);

  try {

    const response = await fetch(
      "http://localhost:8080/api/image/remove-background",
      {
        method: "POST",
        body: formData
      }
    );

    const data = await response.json();

    setStatus(data.message);

    setProcessedImage(
      "http://localhost:8080/outputs/background_removed.png?t=" +
      Date.now()
    );

  } catch (error) {

    setStatus("Error connecting to backend");
  }
};
const handleShapeDetection = async () => {
  
  if (!selectedFile) {

    setStatus("Please upload an image first");
    return;
  }

  const formData = new FormData();

  formData.append("image", selectedFile);

  try {

    const response = await fetch(
      "http://localhost:8080/api/image/detect-shape",
      {
        method: "POST",
        body: formData
      }
    );

    const data = await response.json();

    setStatus(data.message);

    setDetectedShape(data.result);

  } catch (error) {

    setStatus("Error connecting to backend");
  }
};
  return (
    <div className="container">
      <h1>Image Processing App</h1>

      <input
        type="file"
        accept="image/*"
        onChange={handleImageUpload}
      />
      <h3>Upload Overlay Image</h3>

<input
  type="file"
  accept="image/*"
  onChange={(e) =>
    setOverlayFile(e.target.files[0])
  }
/>
      <p>
  Width: {width}px | Height: {height}px
</p>
      <div className="image-section">
        <div className="image-box">
          <h3>Original Image</h3>

          {image && (
            <img
              src={image}
              alt="Original"
              className="preview-image"
            />
          )}
        </div>
        <div className="image-box">
  <h3>Processed Image</h3>

  {processedImage && (
    <img
      src={processedImage}
      alt="Processed"
      className="preview-image"
    />
  )}
</div>
      </div>
      <div>
  <label>Brightness: {brightness}</label>

  <input
    type="range"
    min="-100"
    max="100"
    value={brightness}
    onChange={(e) => setBrightness(e.target.value)}
  />
  <label>contrast: {contrast}</label>
  <input
  type="range"
  min="-100"
  max="100"
  value={contrast}
  onChange={(e) => setContrast(e.target.value)}
/>
<label>Zoom: {zoomFactor}x</label>

  <input
     type="range"
    min="1"
    max="5"
    value={zoomFactor}
    onChange={(e) => setZoomFactor(Number(e.target.value))}
  />
</div>
<div className="operations-panel">
      <button onClick={handleGrayscale}>
  Grayscale
</button>

<button onClick={handleBlur}>
  Blur
</button>
<button onClick={handleSharpen}>
  Sharpen
</button>
<button onClick={handleRotate}>
  Rotate
</button>
<button onClick={handleFlipHorizontal}>
  Flip Horizontal
</button>
<button onClick={handleFlipVertical}>
  Flip Vertical
</button>
<button onClick={handleBrightness}>
  Apply Brightness
</button>
<button onClick={handleContrast}>
  Apply Contrast
</button>
<button onClick={handleZoomIn}>
  Zoom in
</button>
<button onClick={handleZoomOut}>
  Zoom Out
</button>
<button onClick={handleShapeDetection}>
  Detect Shape
</button>
<button onClick={handleLayer}>
  Layer Images
</button>
<button onClick={handleBackgroundRemoval}>
  Remove Background
</button>
<button onClick={handleDownload}>
  Download
</button>
</div>
<div className="status-box">
  {status}
</div>

{detectedShape && (
  <div className="shape-result">
    <h3>Shape Classification Result</h3>
    <h2>{detectedShape}</h2>
  </div>
)}
</div>
);
}
export default App;
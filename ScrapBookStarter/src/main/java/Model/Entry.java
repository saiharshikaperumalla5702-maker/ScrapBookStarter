package Model;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.time.Instant;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

public class Entry {
    private String description;
    private String fileLocation;
    private boolean liked = false;
    private final long fileSizeBytes;
    private final Instant lastModified;

    public Entry(String description, String fileLocation) {
        this.description = description == null ? "" : description.trim();
        this.fileLocation = fileLocation == null ? "" : fileLocation.trim();

        FileMetadata metadata = resolveFileMetadata(this.fileLocation);
        this.fileSizeBytes = metadata.fileSizeBytes();
        this.lastModified = metadata.lastModified();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description == null ? "" : description.trim();
    }

    public String getFileLocation() {
        return fileLocation;
    }

    public void setFileLocation(String fileLocation) {
        this.fileLocation = fileLocation == null ? "" : fileLocation.trim();
    }

    public boolean isLiked() {
        return liked;
    }

    public void setLiked(boolean liked) {
        this.liked = liked;
    }

    public long getFileSizeBytes() {
        return fileSizeBytes;
    }

    public Instant getLastModified() {
        return lastModified;
    }

    public String getDisplayLabel(int maxLength) {
        String source = description == null ? "" : description;
        String normalized = source.replaceAll("\\s+", " ").trim();
        if (normalized.isEmpty()) {
            return "(No description)";
        }
        if (maxLength < 4 || normalized.length() <= maxLength) {
            return normalized;
        }
        return normalized.substring(0, maxLength - 3) + "...";
    }

    public ImageIcon loadScaledImageIcon(int maxWidth, int maxHeight) {
        if (fileLocation == null || fileLocation.isBlank()) {
            return null;
        }

        try {
            BufferedImage image = loadImage();
            if (image == null) {
                return null;
            }

            int safeWidth = Math.max(1, maxWidth);
            int safeHeight = Math.max(1, maxHeight);
            int originalWidth = image.getWidth();
            int originalHeight = image.getHeight();

            double scale = Math.min((double) safeWidth / originalWidth,
                                    (double) safeHeight / originalHeight);
            scale = Math.min(scale, 1.0d);

            int targetWidth = Math.max(1, (int) Math.round(originalWidth * scale));
            int targetHeight = Math.max(1, (int) Math.round(originalHeight * scale));

            Image scaled = image.getScaledInstance(targetWidth, targetHeight, Image.SCALE_SMOOTH);
            return new ImageIcon(scaled);
        } catch (IOException ex) {
            return null;
        }
    }

    private BufferedImage loadImage() throws IOException {
        if (fileLocation.startsWith("http://") || fileLocation.startsWith("https://")) {
            return ImageIO.read(new URL(fileLocation));
        }

        if (fileLocation.startsWith("file:/")) {
            return ImageIO.read(new URL(fileLocation));
        }

        return ImageIO.read(new File(fileLocation));
    }

    private static FileMetadata resolveFileMetadata(String location) {
        if (location == null || location.isBlank()) {
            return FileMetadata.empty();
        }

        try {
            File file;
            if (location.startsWith("file:/")) {
                file = new File(new URL(location).toURI());
            } else if (location.startsWith("http://") || location.startsWith("https://")) {
                return FileMetadata.empty();
            } else {
                file = new File(location);
            }

            if (!file.exists() || !file.isFile()) {
                return FileMetadata.empty();
            }

            long size = file.length();
            Instant modified = Instant.ofEpochMilli(file.lastModified());
            return new FileMetadata(size, modified);
        } catch (Exception ex) {
            return FileMetadata.empty();
        }
    }

    private record FileMetadata(long fileSizeBytes, Instant lastModified) {
        private static FileMetadata empty() {
            return new FileMetadata(-1L, null);
        }
    }
}
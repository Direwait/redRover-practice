package com.example.task9;

public class Block {
    private int width, length, height;

    public Block(int[] dimensions) {
        this.width = dimensions[0];
        this.length = dimensions[1];
        this.height = dimensions[2];
    }

    public int getWidth() { return width; }
    public int getLength() { return length; }
    public int getHeight() { return height; }

    public int getVolume() {
        return width * length * height;
    }

    public int getSurfaceArea() {
        return 2 * (width*length + width*height + length*height);
    }
}

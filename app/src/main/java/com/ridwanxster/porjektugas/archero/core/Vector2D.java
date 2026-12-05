package com.ridwanxster.porjektugas.archero.core;

public final class Vector2D {
    public float x;
    public float y;

    public Vector2D() { this(0f, 0f); }
    public Vector2D(float x, float y) { this.x = x; this.y = y; }
    public Vector2D set(float x, float y) { this.x = x; this.y = y; return this; }
    public Vector2D set(Vector2D other) { return set(other.x, other.y); }
    public Vector2D add(Vector2D other) { x += other.x; y += other.y; return this; }
    public Vector2D scale(float value) { x *= value; y *= value; return this; }
    public Vector2D copy() { return new Vector2D(x, y); }
    public float length() { return (float) Math.sqrt(x * x + y * y); }
    public float distanceTo(Vector2D other) { return (float) Math.hypot(x - other.x, y - other.y); }
    public Vector2D normalize() { float length = length(); if (length > 0.0001f) { x /= length; y /= length; } return this; }
    public Vector2D rotate(float radians) { float nx = (float) (x * Math.cos(radians) - y * Math.sin(radians)); y = (float) (x * Math.sin(radians) + y * Math.cos(radians)); x = nx; return this; }
    public Vector2D reflect(Vector2D normal) { float dot = x * normal.x + y * normal.y; x -= 2f * dot * normal.x; y -= 2f * dot * normal.y; return this; }
    public static Vector2D subtract(Vector2D a, Vector2D b) { return new Vector2D(a.x - b.x, a.y - b.y); }
}

package org.gorkem.javaoop.generics;

public class Box<T> {

    private T content;

    public Box() {
    }

    public Box(T content) {
        this.content = content;
    }

    public T get() {
        return content;
    }

    public void set(T content) {
        this.content = content;
    }

    public boolean isEmpty() {
        return content == null;
    }

    public static double sumTwo(Box<? extends Number> a, Box<? extends Number> b) {
        // TODO [G4.1]: Producer Extends — a ve b kutularındaki değerleri doubleValue() ile okuyup topla;
        // kutu boşsa (isEmpty()) 0.0 say.
        throw new UnsupportedOperationException("TODO G4.1");
    }

    public static void putDefaultIfEmpty(Box<? super Integer> box, int defaultValue) {
        // TODO [G4.2]: Consumer Super — box boşsa (isEmpty()) box.set(defaultValue) ile varsayılan değeri yaz;
        // doluysa dokunma.
        throw new UnsupportedOperationException("TODO G4.2");
    }
}

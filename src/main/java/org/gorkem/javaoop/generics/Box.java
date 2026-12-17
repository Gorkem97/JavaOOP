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
        if (a.isEmpty() && b.isEmpty()) {
            return 0.0;
        } else if (a.isEmpty()) {
            return b.get().doubleValue();
        } else if (b.isEmpty()) {
            return a.get().doubleValue();
        } else {
            return a.get().doubleValue() + b.get().doubleValue();
        }
    }

    public static void putDefaultIfEmpty(Box<? super Integer> box, int defaultValue) {
        // TODO [G4.2]: Consumer Super — box boşsa (isEmpty()) box.set(defaultValue) ile varsayılan değeri yaz;
        // doluysa dokunma.
        if (box.isEmpty()) {
            box.set(defaultValue);
        }
    }
}

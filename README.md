# Practice Ring Buffer Implementation


This is a toy Ring Buffer implementation written in **Java 26**.
This project was created to practice the **TDD workflow**.


## Implementation Details

This implementation does not raise an error/Exception when full.
Instead it starts overwriting the oldest values.

The Ring Buffer is implemented to hold  values of type *double*.


The Ring Buffer throws an Exception when `pop()` is called while empty.
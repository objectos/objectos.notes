/*
 * Copyright (C) 2023-2026 Objectos Software LTDA.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package objectos.notes;

/// An object responsible for sending the notes of a program; it behaves as an
/// event listener.
public interface NoteSink {

  /// A no-op `NoteSink` implementation.
  static class NoOp implements NoteSink {

    /// Sole constructor.
    protected NoOp() {}

    /// Creates a new `NoOp` instance.
    ///
    /// @return a newly created `NoOp` instance
    public static NoOp create() {
      return new NoOp();
    }

    /// Returns `false`.
    ///
    /// @param note a note instance (ignored)
    ///
    /// @return `false`
    @Override
    public boolean isEnabled(Note note) {
      return false;
    }

    /// Does nothing, this is a no-op sink.
    ///
    /// @param note a note instance (ignored)
    @Override
    public void send(Note0 note) {}

    /// Does nothing, this is a no-op sink.
    ///
    /// @param <T1> type of the note argument
    /// @param note a note instance (ignored)
    /// @param value a value (ignored)
    @Override
    public <T1> void send(Note1<T1> note, T1 value) {}

    /// Does nothing, this is a no-op sink.
    ///
    /// @param <T1> type of the first note argument
    /// @param <T2> type of the second note argument
    /// @param note a note instance (ignored)
    /// @param value1 a first value (ignored)
    /// @param value2 a second value (ignored)
    @Override
    public <T1, T2> void send(Note2<T1, T2> note, T1 value1, T2 value2) {}

    /// Does nothing, this is a no-op sink.
    ///
    /// @param <T1> type of the first note argument
    /// @param <T2> type of the second note argument
    /// @param <T3> type of the third note argument
    /// @param note a note instance (ignored)
    /// @param value1 a first value (ignored)
    /// @param value2 a second value (ignored)
    /// @param value3 a third value (ignored)
    @Override
    public <T1, T2, T3> void send(Note3<T1, T2, T3> note, T1 value1, T2 value2, T3 value3) {}

    /// Does nothing, this is a no-op sink.
    ///
    /// @param note a note instance (ignored)
    /// @param value a value (ignored)
    @Override
    public void send(NoteInt1 note, int value) {}

    /// Does nothing, this is a no-op sink.
    ///
    /// @param note a note instance (ignored)
    /// @param value1 a first value (ignored)
    /// @param value2 a second value (ignored)
    @Override
    public void send(NoteInt2 note, int value1, int value2) {}

    /// Does nothing, this is a no-op sink.
    ///
    /// @param note a note instance (ignored)
    /// @param value1 a first value (ignored)
    /// @param value2 a second value (ignored)
    /// @param value3 a third value (ignored)
    @Override
    public void send(NoteInt3 note, int value1, int value2, int value3) {}

    /// Does nothing, this is a no-op sink.
    ///
    /// @param note a note instance (ignored)
    /// @param value a value (ignored)
    @Override
    public void send(NoteLong1 note, long value) {}

    /// Does nothing, this is a no-op sink.
    ///
    /// @param <T1> type of the object reference argument
    /// @param note a note instance (ignored)
    /// @param value1 a first value (ignored)
    /// @param value2 a second value (ignored)
    @Override
    public <T1> void send(NoteLong1Ref1<T1> note, long value1, T1 value2) {}

    /// Does nothing, this is a no-op sink.
    ///
    /// @param <T1> type of the first object reference argument
    /// @param <T2> type of the second object reference argument
    /// @param note a note instance (ignored)
    /// @param value1 a first value (ignored)
    /// @param value2 a second value (ignored)
    /// @param value3 a third value (ignored)
    @Override
    public <T1, T2> void send(NoteLong1Ref2<T1, T2> note, long value1, T1 value2, T2 value3) {}

    /// Does nothing, this is a no-op sink.
    ///
    /// @param note a note instance (ignored)
    /// @param value1 a first value (ignored)
    /// @param value2 a second value (ignored)
    @Override
    public void send(NoteLong2 note, long value1, long value2) {}

  }

  /// Returns `true` if the given `note` would be sent by this `NoteSink`
  /// instance.
  ///
  /// @param note the note to test
  ///
  /// @return `true` if the given `note` would be sent
  boolean isEnabled(Note note);

  /// Sends the given note that takes no arguments.
  ///
  /// @param note a note instance
  void send(Note0 note);

  /// Sends the given note that takes one object reference argument.
  ///
  /// @param <T1> type of the note argument
  /// @param note a note instance
  /// @param value argument of the consumed note (can be null)
  <T1> void send(Note1<T1> note, T1 value);

  /// Sends the given note that takes two object reference arguments.
  ///
  /// @param <T1> type of the first note argument
  /// @param <T2> type of the second note argument
  /// @param note a note instance
  /// @param value1 first argument of the consumed note (can be null)
  /// @param value2 second argument of the consumed note (can be null)
  <T1, T2> void send(Note2<T1, T2> note, T1 value1, T2 value2);

  /// Sends the given note that takes three object reference arguments.
  ///
  /// @param <T1> type of the first note argument
  /// @param <T2> type of the second note argument
  /// @param <T3> type of the third note argument
  /// @param note a note instance
  /// @param value1 first argument of the consumed note (can be null)
  /// @param value2 second argument of the consumed note (can be null)
  /// @param value3 third argument of the consumed note (can be null)
  <T1, T2, T3> void send(Note3<T1, T2, T3> note, T1 value1, T2 value2, T3 value3);

  /// Sends the given note that takes an `int` argument.
  ///
  /// @param note a note instance
  /// @param value argument of the consumed note
  void send(NoteInt1 note, int value);

  /// Sends the given note that takes two `int` arguments.
  ///
  /// @param note a note instance
  /// @param value1 first argument of the consumed note
  /// @param value2 second argument of the consumed note
  void send(NoteInt2 note, int value1, int value2);

  /// Sends the given note that takes three `int` arguments.
  ///
  /// @param note a note instance
  /// @param value1 first argument of the consumed note
  /// @param value2 second argument of the consumed note
  /// @param value3 third argument of the consumed note
  void send(NoteInt3 note, int value1, int value2, int value3);

  /// Sends the given note that takes a `long` argument.
  ///
  /// @param note a note instance
  /// @param value argument of the consumed note
  void send(NoteLong1 note, long value);

  /// Sends the given note that takes a `long` and an object reference
  /// arguments.
  ///
  /// @param <T1> type of the object reference argument
  /// @param note a note instance
  /// @param value1 first argument of the consumed note
  /// @param value2 second argument of the consumed note
  <T1> void send(NoteLong1Ref1<T1> note, long value1, T1 value2);

  /// Sends the given note that takes a `long` and two object reference
  /// arguments.
  ///
  /// @param <T1> type of the first object reference argument
  /// @param <T2> type of the second object reference argument
  /// @param note a note instance
  /// @param value1 first argument of the consumed note
  /// @param value2 second argument of the consumed note
  /// @param value3 third argument of the consumed note
  <T1, T2> void send(NoteLong1Ref2<T1, T2> note, long value1, T1 value2, T2 value3);

  /// Sends the given note that takes two `long` arguments.
  ///
  /// @param note a note instance
  /// @param value1 first argument of the consumed note
  /// @param value2 second argument of the consumed note
  void send(NoteLong2 note, long value1, long value2);

}

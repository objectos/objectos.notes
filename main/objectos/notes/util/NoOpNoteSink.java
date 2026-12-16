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
package objectos.notes.util;

import objectos.notes.Note;
import objectos.notes.Note0;
import objectos.notes.Note1;
import objectos.notes.Note2;
import objectos.notes.Note3;
import objectos.notes.NoteLong1;
import objectos.notes.NoteSink;

/// A no-op `NoteSink` implementation.
public class NoOpNoteSink implements NoteSink {

  /// Sole constructor.
  protected NoOpNoteSink() {}

  /// Creates a new `NoOpNoteSink` instance.
  ///
  /// @return a newly created `NoOpNoteSink` instance
  public static NoOpNoteSink create() {
    return new NoOpNoteSink();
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
  public void send(NoteLong1 note, long value) {}

}

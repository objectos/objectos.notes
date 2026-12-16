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

import objectox.notes.NoteImpl;

/// A note that takes two object reference arguments.
///
/// @param <T1> the type of the first note argument
/// @param <T2> the type of the second note argument
public sealed interface Note2<T1, T2> extends Note permits NoteImpl {

  /// Creates a new `Note2` instance with the specified source, key and marker.
  ///
  /// @param <T1> the type of the first note argument
  /// @param <T2> the type of the second note argument
  /// @param source a class instance whose canonical name will be used as the
  ///        source of the note
  /// @param key the key of the note
  /// @param marker the marker to associate to the note
  ///
  /// @return a newly created note instance
  @SuppressWarnings("unchecked")
  static <T1, T2> Note2<T1, T2> create(Class<?> source, String key, NoteMarker marker) {
    return (Note2<T1, T2>) new NoteImpl(source, key, marker);
  }

  /// Creates a new `Note2` instance with the specified source, key and marker.
  ///
  /// @param <T1> the type of the first note argument
  /// @param <T2> the type of the second note argument
  /// @param source the source of the note
  /// @param key the key of the note
  /// @param marker the marker to associate to the note
  ///
  /// @return a newly created note instance
  @SuppressWarnings("unchecked")
  static <T1, T2> Note2<T1, T2> create(String source, String key, NoteMarker marker) {
    return (Note2<T1, T2>) new NoteImpl(source, key, marker);
  }

}

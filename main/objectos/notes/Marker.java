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

import objectox.notes.NoteLevel;

/// Markers help to filter out note instances.
public sealed interface Marker permits NoteLevel {

  /// The TRACE level is typically used for events that are for detailed
  /// internal workings.
  Marker TRACE = NoteLevel.TRACE;

  /// The DEBUG level is typically used for events that are for debugging
  /// purposes.
  Marker DEBUG = NoteLevel.DEBUG;

  /// The INFO level is typically used for events that are informational.
  Marker INFO = NoteLevel.INFO;

  /// The WARN level is typically used for events demanding attention.
  Marker WARN = NoteLevel.WARN;

  /// The ERROR level is typically used for events demanding immediate
  /// attention.
  Marker ERROR = NoteLevel.ERROR;

  /// Returns the name of this marker.
  ///
  /// @return the name of this marker
  String name();

}

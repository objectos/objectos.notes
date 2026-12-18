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

/// Represents the severity of a `Note`. They may be used by `NoteSink`
/// instances to limit which notes are actually sent.
public enum Level implements Marker {

  /// The TRACE level is typically used for events that are for detailed
  /// internal workings.
  TRACE,

  /// The DEBUG level is typically used for events that are for debugging
  /// purposes.
  DEBUG,

  /// The INFO level is typically used for events that are informational.
  INFO,

  /// The WARN level is typically used for events demanding attention.
  WARN,

  /// The ERROR level is typically used for events demanding immediate
  /// attention.
  ERROR;

}

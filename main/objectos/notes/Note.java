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

/// Represents a note definition.
public sealed interface Note
    permits
    Note0,
    Note1,
    Note2,
    Note3,
    NoteInt1,
    NoteInt2,
    NoteInt3,
    NoteLong1,
    NoteLong1Ref1,
    NoteLong1Ref2,
    NoteLong2 {

  /// Returns `true` if this note has the specified marker.
  ///
  /// @param marker the marker
  ///
  /// @return `true` if this note has the specified marker
  default boolean has(NoteMarker marker) {
    final NoteMarker self;
    self = marker();

    return self.equals(marker);
  }

  /// Returns `true` if this note has at least one of the specified markers.
  ///
  /// @param marker1 the first marker
  /// @param marker2 the second marker
  ///
  /// @return `true` if this note has at least one of the specified markers
  default boolean hasAny(NoteMarker marker1, NoteMarker marker2) {
    final NoteMarker self;
    self = marker();

    return self.equals(marker1)
        || self.equals(marker2);
  }

  /// Returns `true` if this note has at least one of the specified markers.
  ///
  /// @param marker1 the first marker
  /// @param marker2 the second marker
  /// @param marker3 the third marker
  ///
  /// @return `true` if this note has at least one of the specified markers
  default boolean hasAny(NoteMarker marker1, NoteMarker marker2, NoteMarker marker3) {
    final NoteMarker self;
    self = marker();

    return self.equals(marker1)
        || self.equals(marker2)
        || self.equals(marker3);
  }

  /// Returns `true` if this note has at least one of the specified markers.
  ///
  /// @param marker1 the first marker
  /// @param marker2 the second marker
  /// @param marker3 the third marker
  /// @param marker4 the fourth marker
  ///
  /// @return `true` if this note has at least one of the specified markers
  default boolean hasAny(NoteMarker marker1, NoteMarker marker2, NoteMarker marker3, NoteMarker marker4) {
    final NoteMarker self;
    self = marker();

    return self.equals(marker1)
        || self.equals(marker2)
        || self.equals(marker3)
        || self.equals(marker4);
  }

  /// Returns the key of this note. The key of a note is a name that uniquely
  /// identifies a note within a given source.
  ///
  /// @return the key of this note
  String key();

  /// Returns the first marker of this note.
  ///
  /// @return the first marker of this note
  NoteMarker marker();

  /// Returns the source of this note. The source of a note is a name that
  /// indicates the origin of a note. The source is typically the fully
  /// qualified name of the class where the note is declared.
  ///
  /// @return the source of this note
  String source();

}

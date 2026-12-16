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
package objectox.notes;

import java.util.Objects;
import objectos.notes.Note0;
import objectos.notes.Note1;
import objectos.notes.Note2;
import objectos.notes.Note3;
import objectos.notes.NoteInt1;
import objectos.notes.NoteInt2;
import objectos.notes.NoteInt3;
import objectos.notes.NoteLong1;
import objectos.notes.NoteLong1Ref1;
import objectos.notes.NoteLong1Ref2;
import objectos.notes.NoteLong2;
import objectos.notes.NoteMarker;

public record NoteImpl(String source, String key, NoteMarker marker)
    implements
    Note0,
    Note1<Object>,
    Note2<Object, Object>,
    Note3<Object, Object, Object>,

    NoteInt1,
    NoteInt2,
    NoteInt3,

    NoteLong1,
    NoteLong1Ref1<Object>,
    NoteLong1Ref2<Object, Object>,
    NoteLong2 {

  public NoteImpl(Class<?> source, String key, NoteMarker marker) {
    this(
        source.getCanonicalName(),

        key,

        marker
    );
  }

  public NoteImpl {
    Objects.requireNonNull(source, "source == null");

    Objects.requireNonNull(key, "key == null");

    Objects.requireNonNull(marker, "marker == null");
  }

}

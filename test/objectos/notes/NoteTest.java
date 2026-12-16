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

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.expectThrows;

import org.testng.annotations.Test;

public class NoteTest {

  @Test
  public void createClassSource() {
    final Class<?> source;
    source = NoteTest.class;

    final String expectedSource;
    expectedSource = source.getCanonicalName();

    final NoteLong1 long1;
    long1 = NoteLong1.create(source, "long1", Marker.WARN);
    assertNote(long1, expectedSource, "long1", Marker.WARN);

    final Note0 ref0;
    ref0 = Note0.create(source, "ref0", Marker.INFO);
    assertNote(ref0, expectedSource, "ref0", Marker.INFO);

    final Note1<String> ref1;
    ref1 = Note1.create(source, "ref1", Marker.WARN);
    assertNote(ref1, expectedSource, "ref1", Marker.WARN);

    final Note2<String, String> ref2;
    ref2 = Note2.create(source, "ref2", Marker.ERROR);
    assertNote(ref2, expectedSource, "ref2", Marker.ERROR);

    final Note3<String, String, String> ref3;
    ref3 = Note3.create(source, "ref3", Marker.TRACE);
    assertNote(ref3, expectedSource, "ref3", Marker.TRACE);
  }

  @Test
  public void createNullKey() {
    expectThrows(NullPointerException.class, () -> {
      Note0.create(NoteTest.class, null, Marker.INFO);
    });

    expectThrows(NullPointerException.class, () -> {
      Note0.create("source", null, Marker.INFO);
    });
  }

  @Test
  public void createNullMarker() {
    expectThrows(NullPointerException.class, () -> {
      Note0.create(NoteTest.class, "key", null);
    });

    expectThrows(NullPointerException.class, () -> {
      Note0.create("source", "key", null);
    });
  }

  @Test
  public void createNullSource() {
    expectThrows(NullPointerException.class, () -> {
      Note0.create((Class<?>) null, "key", Marker.INFO);
    });

    expectThrows(NullPointerException.class, () -> {
      Note0.create((String) null, "key", Marker.INFO);
    });
  }

  @Test
  public void createStringSource() {
    final String source;
    source = "custom.source";

    final NoteLong1 long1;
    long1 = NoteLong1.create(source, "long1", Marker.WARN);
    assertNote(long1, source, "long1", Marker.WARN);

    final Note0 ref0;
    ref0 = Note0.create(source, "ref0", Marker.INFO);
    assertNote(ref0, source, "ref0", Marker.INFO);

    final Note1<String> ref1;
    ref1 = Note1.create(source, "ref1", Marker.WARN);
    assertNote(ref1, source, "ref1", Marker.WARN);

    final Note2<String, String> ref2;
    ref2 = Note2.create(source, "ref2", Marker.ERROR);
    assertNote(ref2, source, "ref2", Marker.ERROR);

    final Note3<String, String, String> ref3;
    ref3 = Note3.create(source, "ref3", Marker.TRACE);
    assertNote(ref3, source, "ref3", Marker.TRACE);
  }

  @Test
  public void has() {
    final Note note;
    note = Note0.create(NoteTest.class, "key", Marker.INFO);

    assertEquals(note.has(Marker.TRACE), false);
    assertEquals(note.has(Marker.DEBUG), false);
    assertEquals(note.has(Marker.INFO), true);
    assertEquals(note.has(Marker.WARN), false);
    assertEquals(note.has(Marker.ERROR), false);
  }

  @Test
  public void hasAny2() {
    final Note note;
    note = Note0.create(NoteTest.class, "key", Marker.WARN);

    assertEquals(note.hasAny(Marker.WARN, Marker.ERROR), true);
    assertEquals(note.hasAny(Marker.ERROR, Marker.WARN), true);
    assertEquals(note.hasAny(Marker.TRACE, Marker.DEBUG), false);
  }

  @Test
  public void hasAny3() {
    final Note note;
    note = Note0.create(NoteTest.class, "key", Marker.INFO);

    assertEquals(note.hasAny(Marker.INFO, Marker.WARN, Marker.ERROR), true);
    assertEquals(note.hasAny(Marker.WARN, Marker.INFO, Marker.ERROR), true);
    assertEquals(note.hasAny(Marker.WARN, Marker.ERROR, Marker.INFO), true);
    assertEquals(note.hasAny(Marker.TRACE, Marker.DEBUG, Marker.ERROR), false);
  }

  @Test
  public void hasAny4() {
    final Note note;
    note = Note0.create(NoteTest.class, "key", Marker.DEBUG);

    assertEquals(note.hasAny(Marker.DEBUG, Marker.INFO, Marker.WARN, Marker.ERROR), true);
    assertEquals(note.hasAny(Marker.INFO, Marker.DEBUG, Marker.WARN, Marker.ERROR), true);
    assertEquals(note.hasAny(Marker.INFO, Marker.WARN, Marker.DEBUG, Marker.ERROR), true);
    assertEquals(note.hasAny(Marker.INFO, Marker.WARN, Marker.ERROR, Marker.DEBUG), true);
    assertEquals(note.hasAny(Marker.TRACE, Marker.INFO, Marker.WARN, Marker.ERROR), false);
  }

  @Test
  public void markers() {
    assertEquals(Marker.TRACE.name(), "TRACE");
    assertEquals(Marker.DEBUG.name(), "DEBUG");
    assertEquals(Marker.INFO.name(), "INFO");
    assertEquals(Marker.WARN.name(), "WARN");
    assertEquals(Marker.ERROR.name(), "ERROR");
  }

  private void assertNote(Note note, String source, String key, Marker marker) {
    assertEquals(note.source(), source);
    assertEquals(note.key(), key);
    assertEquals(note.marker(), marker);
  }

}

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
    long1 = NoteLong1.create(source, "long1", Level.WARN);
    assertNote(long1, expectedSource, "long1", Level.WARN);

    final Note0 ref0;
    ref0 = Note0.create(source, "ref0", Level.INFO);
    assertNote(ref0, expectedSource, "ref0", Level.INFO);

    final Note1<String> ref1;
    ref1 = Note1.create(source, "ref1", Level.WARN);
    assertNote(ref1, expectedSource, "ref1", Level.WARN);

    final Note2<String, String> ref2;
    ref2 = Note2.create(source, "ref2", Level.ERROR);
    assertNote(ref2, expectedSource, "ref2", Level.ERROR);

    final Note3<String, String, String> ref3;
    ref3 = Note3.create(source, "ref3", Level.TRACE);
    assertNote(ref3, expectedSource, "ref3", Level.TRACE);
  }

  @Test
  public void createNullKey() {
    expectThrows(NullPointerException.class, () -> {
      Note0.create(NoteTest.class, null, Level.INFO);
    });

    expectThrows(NullPointerException.class, () -> {
      Note0.create("source", null, Level.INFO);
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
      Note0.create((Class<?>) null, "key", Level.INFO);
    });

    expectThrows(NullPointerException.class, () -> {
      Note0.create((String) null, "key", Level.INFO);
    });
  }

  @Test
  public void createStringSource() {
    final String source;
    source = "custom.source";

    final NoteLong1 long1;
    long1 = NoteLong1.create(source, "long1", Level.WARN);
    assertNote(long1, source, "long1", Level.WARN);

    final Note0 ref0;
    ref0 = Note0.create(source, "ref0", Level.INFO);
    assertNote(ref0, source, "ref0", Level.INFO);

    final Note1<String> ref1;
    ref1 = Note1.create(source, "ref1", Level.WARN);
    assertNote(ref1, source, "ref1", Level.WARN);

    final Note2<String, String> ref2;
    ref2 = Note2.create(source, "ref2", Level.ERROR);
    assertNote(ref2, source, "ref2", Level.ERROR);

    final Note3<String, String, String> ref3;
    ref3 = Note3.create(source, "ref3", Level.TRACE);
    assertNote(ref3, source, "ref3", Level.TRACE);
  }

  @Test
  public void has() {
    final Note note;
    note = Note0.create(NoteTest.class, "key", Level.INFO);

    assertEquals(note.has(Level.TRACE), false);
    assertEquals(note.has(Level.DEBUG), false);
    assertEquals(note.has(Level.INFO), true);
    assertEquals(note.has(Level.WARN), false);
    assertEquals(note.has(Level.ERROR), false);
  }

  @Test
  public void hasAny2() {
    final Note note;
    note = Note0.create(NoteTest.class, "key", Level.WARN);

    assertEquals(note.hasAny(Level.WARN, Level.ERROR), true);
    assertEquals(note.hasAny(Level.ERROR, Level.WARN), true);
    assertEquals(note.hasAny(Level.TRACE, Level.DEBUG), false);
  }

  @Test
  public void hasAny3() {
    final Note note;
    note = Note0.create(NoteTest.class, "key", Level.INFO);

    assertEquals(note.hasAny(Level.INFO, Level.WARN, Level.ERROR), true);
    assertEquals(note.hasAny(Level.WARN, Level.INFO, Level.ERROR), true);
    assertEquals(note.hasAny(Level.WARN, Level.ERROR, Level.INFO), true);
    assertEquals(note.hasAny(Level.TRACE, Level.DEBUG, Level.ERROR), false);
  }

  @Test
  public void hasAny4() {
    final Note note;
    note = Note0.create(NoteTest.class, "key", Level.DEBUG);

    assertEquals(note.hasAny(Level.DEBUG, Level.INFO, Level.WARN, Level.ERROR), true);
    assertEquals(note.hasAny(Level.INFO, Level.DEBUG, Level.WARN, Level.ERROR), true);
    assertEquals(note.hasAny(Level.INFO, Level.WARN, Level.DEBUG, Level.ERROR), true);
    assertEquals(note.hasAny(Level.INFO, Level.WARN, Level.ERROR, Level.DEBUG), true);
    assertEquals(note.hasAny(Level.TRACE, Level.INFO, Level.WARN, Level.ERROR), false);
  }

  @Test
  public void levels() {
    assertEquals(Level.TRACE.name(), "TRACE");
    assertEquals(Level.DEBUG.name(), "DEBUG");
    assertEquals(Level.INFO.name(), "INFO");
    assertEquals(Level.WARN.name(), "WARN");
    assertEquals(Level.ERROR.name(), "ERROR");
  }

  private void assertNote(Note note, String source, String key, Marker marker) {
    assertEquals(note.source(), source);
    assertEquals(note.key(), key);
    assertEquals(note.marker(), marker);
  }

}

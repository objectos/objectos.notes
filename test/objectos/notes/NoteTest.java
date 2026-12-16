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

    final Note.Int1 int1;
    int1 = Note.Int1.create(source, "int1", Note.TRACE);
    assertNote(int1, expectedSource, "int1", Note.TRACE);

    final Note.Int2 int2;
    int2 = Note.Int2.create(source, "int2", Note.DEBUG);
    assertNote(int2, expectedSource, "int2", Note.DEBUG);

    final Note.Int3 int3;
    int3 = Note.Int3.create(source, "int3", Note.INFO);
    assertNote(int3, expectedSource, "int3", Note.INFO);

    final Note.Long1 long1;
    long1 = Note.Long1.create(source, "long1", Note.WARN);
    assertNote(long1, expectedSource, "long1", Note.WARN);

    final Note.Long1Ref1<String> long1Ref1;
    long1Ref1 = Note.Long1Ref1.create(source, "long1Ref1", Note.ERROR);
    assertNote(long1Ref1, expectedSource, "long1Ref1", Note.ERROR);

    final Note.Long1Ref2<String, String> long1Ref2;
    long1Ref2 = Note.Long1Ref2.create(source, "long1Ref2", Note.TRACE);
    assertNote(long1Ref2, expectedSource, "long1Ref2", Note.TRACE);

    final Note.Long2 long2;
    long2 = Note.Long2.create(source, "long2", Note.DEBUG);
    assertNote(long2, expectedSource, "long2", Note.DEBUG);

    final Note.Ref0 ref0;
    ref0 = Note.Ref0.create(source, "ref0", Note.INFO);
    assertNote(ref0, expectedSource, "ref0", Note.INFO);

    final Note.Ref1<String> ref1;
    ref1 = Note.Ref1.create(source, "ref1", Note.WARN);
    assertNote(ref1, expectedSource, "ref1", Note.WARN);

    final Note.Ref2<String, String> ref2;
    ref2 = Note.Ref2.create(source, "ref2", Note.ERROR);
    assertNote(ref2, expectedSource, "ref2", Note.ERROR);

    final Note.Ref3<String, String, String> ref3;
    ref3 = Note.Ref3.create(source, "ref3", Note.TRACE);
    assertNote(ref3, expectedSource, "ref3", Note.TRACE);
  }

  @Test
  public void createNullKey() {
    expectThrows(NullPointerException.class, () -> {
      Note.Ref0.create(NoteTest.class, null, Note.INFO);
    });

    expectThrows(NullPointerException.class, () -> {
      Note.Ref0.create("source", null, Note.INFO);
    });
  }

  @Test
  public void createNullMarker() {
    expectThrows(NullPointerException.class, () -> {
      Note.Ref0.create(NoteTest.class, "key", null);
    });

    expectThrows(NullPointerException.class, () -> {
      Note.Ref0.create("source", "key", null);
    });
  }

  @Test
  public void createNullSource() {
    expectThrows(NullPointerException.class, () -> {
      Note.Ref0.create((Class<?>) null, "key", Note.INFO);
    });

    expectThrows(NullPointerException.class, () -> {
      Note.Ref0.create((String) null, "key", Note.INFO);
    });
  }

  @Test
  public void createStringSource() {
    final String source;
    source = "custom.source";

    final Note.Int1 int1;
    int1 = Note.Int1.create(source, "int1", Note.TRACE);
    assertNote(int1, source, "int1", Note.TRACE);

    final Note.Int2 int2;
    int2 = Note.Int2.create(source, "int2", Note.DEBUG);
    assertNote(int2, source, "int2", Note.DEBUG);

    final Note.Int3 int3;
    int3 = Note.Int3.create(source, "int3", Note.INFO);
    assertNote(int3, source, "int3", Note.INFO);

    final Note.Long1 long1;
    long1 = Note.Long1.create(source, "long1", Note.WARN);
    assertNote(long1, source, "long1", Note.WARN);

    final Note.Long1Ref1<String> long1Ref1;
    long1Ref1 = Note.Long1Ref1.create(source, "long1Ref1", Note.ERROR);
    assertNote(long1Ref1, source, "long1Ref1", Note.ERROR);

    final Note.Long1Ref2<String, String> long1Ref2;
    long1Ref2 = Note.Long1Ref2.create(source, "long1Ref2", Note.TRACE);
    assertNote(long1Ref2, source, "long1Ref2", Note.TRACE);

    final Note.Long2 long2;
    long2 = Note.Long2.create(source, "long2", Note.DEBUG);
    assertNote(long2, source, "long2", Note.DEBUG);

    final Note.Ref0 ref0;
    ref0 = Note.Ref0.create(source, "ref0", Note.INFO);
    assertNote(ref0, source, "ref0", Note.INFO);

    final Note.Ref1<String> ref1;
    ref1 = Note.Ref1.create(source, "ref1", Note.WARN);
    assertNote(ref1, source, "ref1", Note.WARN);

    final Note.Ref2<String, String> ref2;
    ref2 = Note.Ref2.create(source, "ref2", Note.ERROR);
    assertNote(ref2, source, "ref2", Note.ERROR);

    final Note.Ref3<String, String, String> ref3;
    ref3 = Note.Ref3.create(source, "ref3", Note.TRACE);
    assertNote(ref3, source, "ref3", Note.TRACE);
  }

  @Test
  public void has() {
    final Note note;
    note = Note.Ref0.create(NoteTest.class, "key", Note.INFO);

    assertEquals(note.has(Note.TRACE), false);
    assertEquals(note.has(Note.DEBUG), false);
    assertEquals(note.has(Note.INFO), true);
    assertEquals(note.has(Note.WARN), false);
    assertEquals(note.has(Note.ERROR), false);
  }

  @Test
  public void hasAny2() {
    final Note note;
    note = Note.Ref0.create(NoteTest.class, "key", Note.WARN);

    assertEquals(note.hasAny(Note.WARN, Note.ERROR), true);
    assertEquals(note.hasAny(Note.ERROR, Note.WARN), true);
    assertEquals(note.hasAny(Note.TRACE, Note.DEBUG), false);
  }

  @Test
  public void hasAny3() {
    final Note note;
    note = Note.Ref0.create(NoteTest.class, "key", Note.INFO);

    assertEquals(note.hasAny(Note.INFO, Note.WARN, Note.ERROR), true);
    assertEquals(note.hasAny(Note.WARN, Note.INFO, Note.ERROR), true);
    assertEquals(note.hasAny(Note.WARN, Note.ERROR, Note.INFO), true);
    assertEquals(note.hasAny(Note.TRACE, Note.DEBUG, Note.ERROR), false);
  }

  @Test
  public void hasAny4() {
    final Note note;
    note = Note.Ref0.create(NoteTest.class, "key", Note.DEBUG);

    assertEquals(note.hasAny(Note.DEBUG, Note.INFO, Note.WARN, Note.ERROR), true);
    assertEquals(note.hasAny(Note.INFO, Note.DEBUG, Note.WARN, Note.ERROR), true);
    assertEquals(note.hasAny(Note.INFO, Note.WARN, Note.DEBUG, Note.ERROR), true);
    assertEquals(note.hasAny(Note.INFO, Note.WARN, Note.ERROR, Note.DEBUG), true);
    assertEquals(note.hasAny(Note.TRACE, Note.INFO, Note.WARN, Note.ERROR), false);
  }

  @Test
  public void markers() {
    assertEquals(Note.TRACE.name(), "TRACE");
    assertEquals(Note.DEBUG.name(), "DEBUG");
    assertEquals(Note.INFO.name(), "INFO");
    assertEquals(Note.WARN.name(), "WARN");
    assertEquals(Note.ERROR.name(), "ERROR");
  }

  @Test
  public void noOpSink() {
    final Note.NoOpSink sink;
    sink = Note.NoOpSink.create();

    final Class<?> s;
    s = NoteTest.class;

    final Note.Int1 int1;
    int1 = Note.Int1.create(s, "int1", Note.INFO);

    final Note.Int2 int2;
    int2 = Note.Int2.create(s, "int2", Note.INFO);

    final Note.Int3 int3;
    int3 = Note.Int3.create(s, "int3", Note.INFO);

    final Note.Long1 long1;
    long1 = Note.Long1.create(s, "long1", Note.INFO);

    final Note.Long1Ref1<String> long1Ref1;
    long1Ref1 = Note.Long1Ref1.create(s, "long1Ref1", Note.INFO);

    final Note.Long1Ref2<String, String> long1Ref2;
    long1Ref2 = Note.Long1Ref2.create(s, "long1Ref2", Note.INFO);

    final Note.Long2 long2;
    long2 = Note.Long2.create(s, "long2", Note.INFO);

    final Note.Ref0 ref0;
    ref0 = Note.Ref0.create(s, "ref0", Note.INFO);

    final Note.Ref1<String> ref1;
    ref1 = Note.Ref1.create(s, "ref1", Note.INFO);

    final Note.Ref2<String, String> ref2;
    ref2 = Note.Ref2.create(s, "ref2", Note.INFO);

    final Note.Ref3<String, String, String> ref3;
    ref3 = Note.Ref3.create(s, "ref3", Note.INFO);

    assertEquals(sink.isEnabled(ref0), false);

    sink.send(int1, 1);
    sink.send(int2, 1, 2);
    sink.send(int3, 1, 2, 3);
    sink.send(long1, 1L);
    sink.send(long1Ref1, 1L, "a");
    sink.send(long1Ref2, 1L, "a", "b");
    sink.send(long2, 1L, 2L);
    sink.send(ref0);
    sink.send(ref1, "a");
    sink.send(ref2, "a", "b");
    sink.send(ref3, "a", "b", "c");
  }

  private void assertNote(Note note, String source, String key, Note.Marker marker) {
    assertEquals(note.source(), source);
    assertEquals(note.key(), key);
    assertEquals(note.marker(), marker);
  }

}

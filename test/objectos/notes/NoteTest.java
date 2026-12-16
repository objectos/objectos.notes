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

    final NoteInt1 int1;
    int1 = NoteInt1.create(source, "int1", NoteMarker.TRACE);
    assertNote(int1, expectedSource, "int1", NoteMarker.TRACE);

    final NoteInt2 int2;
    int2 = NoteInt2.create(source, "int2", NoteMarker.DEBUG);
    assertNote(int2, expectedSource, "int2", NoteMarker.DEBUG);

    final NoteInt3 int3;
    int3 = NoteInt3.create(source, "int3", NoteMarker.INFO);
    assertNote(int3, expectedSource, "int3", NoteMarker.INFO);

    final NoteLong1 long1;
    long1 = NoteLong1.create(source, "long1", NoteMarker.WARN);
    assertNote(long1, expectedSource, "long1", NoteMarker.WARN);

    final NoteLong1Ref1<String> long1Ref1;
    long1Ref1 = NoteLong1Ref1.create(source, "long1Ref1", NoteMarker.ERROR);
    assertNote(long1Ref1, expectedSource, "long1Ref1", NoteMarker.ERROR);

    final NoteLong1Ref2<String, String> long1Ref2;
    long1Ref2 = NoteLong1Ref2.create(source, "long1Ref2", NoteMarker.TRACE);
    assertNote(long1Ref2, expectedSource, "long1Ref2", NoteMarker.TRACE);

    final NoteLong2 long2;
    long2 = NoteLong2.create(source, "long2", NoteMarker.DEBUG);
    assertNote(long2, expectedSource, "long2", NoteMarker.DEBUG);

    final Note0 ref0;
    ref0 = Note0.create(source, "ref0", NoteMarker.INFO);
    assertNote(ref0, expectedSource, "ref0", NoteMarker.INFO);

    final Note1<String> ref1;
    ref1 = Note1.create(source, "ref1", NoteMarker.WARN);
    assertNote(ref1, expectedSource, "ref1", NoteMarker.WARN);

    final Note2<String, String> ref2;
    ref2 = Note2.create(source, "ref2", NoteMarker.ERROR);
    assertNote(ref2, expectedSource, "ref2", NoteMarker.ERROR);

    final Note3<String, String, String> ref3;
    ref3 = Note3.create(source, "ref3", NoteMarker.TRACE);
    assertNote(ref3, expectedSource, "ref3", NoteMarker.TRACE);
  }

  @Test
  public void createNullKey() {
    expectThrows(NullPointerException.class, () -> {
      Note0.create(NoteTest.class, null, NoteMarker.INFO);
    });

    expectThrows(NullPointerException.class, () -> {
      Note0.create("source", null, NoteMarker.INFO);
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
      Note0.create((Class<?>) null, "key", NoteMarker.INFO);
    });

    expectThrows(NullPointerException.class, () -> {
      Note0.create((String) null, "key", NoteMarker.INFO);
    });
  }

  @Test
  public void createStringSource() {
    final String source;
    source = "custom.source";

    final NoteInt1 int1;
    int1 = NoteInt1.create(source, "int1", NoteMarker.TRACE);
    assertNote(int1, source, "int1", NoteMarker.TRACE);

    final NoteInt2 int2;
    int2 = NoteInt2.create(source, "int2", NoteMarker.DEBUG);
    assertNote(int2, source, "int2", NoteMarker.DEBUG);

    final NoteInt3 int3;
    int3 = NoteInt3.create(source, "int3", NoteMarker.INFO);
    assertNote(int3, source, "int3", NoteMarker.INFO);

    final NoteLong1 long1;
    long1 = NoteLong1.create(source, "long1", NoteMarker.WARN);
    assertNote(long1, source, "long1", NoteMarker.WARN);

    final NoteLong1Ref1<String> long1Ref1;
    long1Ref1 = NoteLong1Ref1.create(source, "long1Ref1", NoteMarker.ERROR);
    assertNote(long1Ref1, source, "long1Ref1", NoteMarker.ERROR);

    final NoteLong1Ref2<String, String> long1Ref2;
    long1Ref2 = NoteLong1Ref2.create(source, "long1Ref2", NoteMarker.TRACE);
    assertNote(long1Ref2, source, "long1Ref2", NoteMarker.TRACE);

    final NoteLong2 long2;
    long2 = NoteLong2.create(source, "long2", NoteMarker.DEBUG);
    assertNote(long2, source, "long2", NoteMarker.DEBUG);

    final Note0 ref0;
    ref0 = Note0.create(source, "ref0", NoteMarker.INFO);
    assertNote(ref0, source, "ref0", NoteMarker.INFO);

    final Note1<String> ref1;
    ref1 = Note1.create(source, "ref1", NoteMarker.WARN);
    assertNote(ref1, source, "ref1", NoteMarker.WARN);

    final Note2<String, String> ref2;
    ref2 = Note2.create(source, "ref2", NoteMarker.ERROR);
    assertNote(ref2, source, "ref2", NoteMarker.ERROR);

    final Note3<String, String, String> ref3;
    ref3 = Note3.create(source, "ref3", NoteMarker.TRACE);
    assertNote(ref3, source, "ref3", NoteMarker.TRACE);
  }

  @Test
  public void has() {
    final Note note;
    note = Note0.create(NoteTest.class, "key", NoteMarker.INFO);

    assertEquals(note.has(NoteMarker.TRACE), false);
    assertEquals(note.has(NoteMarker.DEBUG), false);
    assertEquals(note.has(NoteMarker.INFO), true);
    assertEquals(note.has(NoteMarker.WARN), false);
    assertEquals(note.has(NoteMarker.ERROR), false);
  }

  @Test
  public void hasAny2() {
    final Note note;
    note = Note0.create(NoteTest.class, "key", NoteMarker.WARN);

    assertEquals(note.hasAny(NoteMarker.WARN, NoteMarker.ERROR), true);
    assertEquals(note.hasAny(NoteMarker.ERROR, NoteMarker.WARN), true);
    assertEquals(note.hasAny(NoteMarker.TRACE, NoteMarker.DEBUG), false);
  }

  @Test
  public void hasAny3() {
    final Note note;
    note = Note0.create(NoteTest.class, "key", NoteMarker.INFO);

    assertEquals(note.hasAny(NoteMarker.INFO, NoteMarker.WARN, NoteMarker.ERROR), true);
    assertEquals(note.hasAny(NoteMarker.WARN, NoteMarker.INFO, NoteMarker.ERROR), true);
    assertEquals(note.hasAny(NoteMarker.WARN, NoteMarker.ERROR, NoteMarker.INFO), true);
    assertEquals(note.hasAny(NoteMarker.TRACE, NoteMarker.DEBUG, NoteMarker.ERROR), false);
  }

  @Test
  public void hasAny4() {
    final Note note;
    note = Note0.create(NoteTest.class, "key", NoteMarker.DEBUG);

    assertEquals(note.hasAny(NoteMarker.DEBUG, NoteMarker.INFO, NoteMarker.WARN, NoteMarker.ERROR), true);
    assertEquals(note.hasAny(NoteMarker.INFO, NoteMarker.DEBUG, NoteMarker.WARN, NoteMarker.ERROR), true);
    assertEquals(note.hasAny(NoteMarker.INFO, NoteMarker.WARN, NoteMarker.DEBUG, NoteMarker.ERROR), true);
    assertEquals(note.hasAny(NoteMarker.INFO, NoteMarker.WARN, NoteMarker.ERROR, NoteMarker.DEBUG), true);
    assertEquals(note.hasAny(NoteMarker.TRACE, NoteMarker.INFO, NoteMarker.WARN, NoteMarker.ERROR), false);
  }

  @Test
  public void markers() {
    assertEquals(NoteMarker.TRACE.name(), "TRACE");
    assertEquals(NoteMarker.DEBUG.name(), "DEBUG");
    assertEquals(NoteMarker.INFO.name(), "INFO");
    assertEquals(NoteMarker.WARN.name(), "WARN");
    assertEquals(NoteMarker.ERROR.name(), "ERROR");
  }

  @Test
  public void noOpSink() {
    final NoteSink.NoOp sink;
    sink = NoteSink.NoOp.create();

    final Class<?> s;
    s = NoteTest.class;

    final NoteInt1 int1;
    int1 = NoteInt1.create(s, "int1", NoteMarker.INFO);

    final NoteInt2 int2;
    int2 = NoteInt2.create(s, "int2", NoteMarker.INFO);

    final NoteInt3 int3;
    int3 = NoteInt3.create(s, "int3", NoteMarker.INFO);

    final NoteLong1 long1;
    long1 = NoteLong1.create(s, "long1", NoteMarker.INFO);

    final NoteLong1Ref1<String> long1Ref1;
    long1Ref1 = NoteLong1Ref1.create(s, "long1Ref1", NoteMarker.INFO);

    final NoteLong1Ref2<String, String> long1Ref2;
    long1Ref2 = NoteLong1Ref2.create(s, "long1Ref2", NoteMarker.INFO);

    final NoteLong2 long2;
    long2 = NoteLong2.create(s, "long2", NoteMarker.INFO);

    final Note0 ref0;
    ref0 = Note0.create(s, "ref0", NoteMarker.INFO);

    final Note1<String> ref1;
    ref1 = Note1.create(s, "ref1", NoteMarker.INFO);

    final Note2<String, String> ref2;
    ref2 = Note2.create(s, "ref2", NoteMarker.INFO);

    final Note3<String, String, String> ref3;
    ref3 = Note3.create(s, "ref3", NoteMarker.INFO);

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

  private void assertNote(Note note, String source, String key, NoteMarker marker) {
    assertEquals(note.source(), source);
    assertEquals(note.key(), key);
    assertEquals(note.marker(), marker);
  }

}

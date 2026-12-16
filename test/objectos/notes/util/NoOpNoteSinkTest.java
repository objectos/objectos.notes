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

import static org.testng.Assert.assertEquals;

import objectos.notes.Marker;
import objectos.notes.Note0;
import objectos.notes.Note1;
import objectos.notes.Note2;
import objectos.notes.Note3;
import objectos.notes.NoteLong1;
import org.testng.annotations.Test;

public class NoOpNoteSinkTest {

  @Test
  public void noOpSink() {
    final NoOpNoteSink sink;
    sink = NoOpNoteSink.create();

    final Class<?> s;
    s = NoOpNoteSinkTest.class;

    final Note0 ref0;
    ref0 = Note0.create(s, "ref0", Marker.INFO);

    final Note1<String> ref1;
    ref1 = Note1.create(s, "ref1", Marker.INFO);

    final Note2<String, String> ref2;
    ref2 = Note2.create(s, "ref2", Marker.INFO);

    final Note3<String, String, String> ref3;
    ref3 = Note3.create(s, "ref3", Marker.INFO);

    final NoteLong1 long1;
    long1 = NoteLong1.create(s, "long1", Marker.INFO);

    assertEquals(sink.isEnabled(ref0), false);

    sink.send(ref0);
    sink.send(ref1, "a");
    sink.send(ref2, "a", "b");
    sink.send(ref3, "a", "b", "c");
    sink.send(long1, 1L);
  }

}

package qa;

import java.io.Closeable;
import java.io.IOException;
import kotlin.Metadata;
import ma.InterfaceC46462a1;
import org.jetbrains.annotations.NotNull;

/* compiled from: JsonWriter.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\u000f\u0010\u0003\u001a\u00020\u0000H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0000H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0000H&¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0000H&¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\bH&¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\u0000H&¢\u0006\u0004\b\u000e\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0018H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u001bH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u001eH&¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006$À\u0006\u0001"}, m122960d2 = {"Lqa/g;", "Ljava/io/Closeable;", "Lokio/Closeable;", "beginArray", "()Lqa/g;", "endArray", "beginObject", "endObject", "", "name", "r0", "(Ljava/lang/String;)Lqa/g;", "value", "D", "Y0", "", "f0", "(Z)Lqa/g;", "", "W", "(D)Lqa/g;", "", "T", "(I)Lqa/g;", "", "S", "(J)Lqa/g;", "Lqa/e;", "U", "(Lqa/e;)Lqa/g;", "Lma/a1;", "B", "(Lma/a1;)Lqa/g;", "getPath", "()Ljava/lang/String;", "path", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qa.g */
/* loaded from: classes12.dex */
public interface InterfaceC62145g extends Closeable {
    @NotNull
    /* renamed from: B */
    InterfaceC62145g mo193575B(@NotNull InterfaceC46462a1 value) throws IOException;

    @NotNull
    /* renamed from: D */
    InterfaceC62145g mo193576D(@NotNull String value) throws IOException;

    @NotNull
    /* renamed from: S */
    InterfaceC62145g mo193577S(long value) throws IOException;

    @NotNull
    /* renamed from: T */
    InterfaceC62145g mo193578T(int value) throws IOException;

    @NotNull
    /* renamed from: U */
    InterfaceC62145g mo193579U(@NotNull C62143e value) throws IOException;

    @NotNull
    /* renamed from: W */
    InterfaceC62145g mo193580W(double value) throws IOException;

    @NotNull
    /* renamed from: Y0 */
    InterfaceC62145g mo193581Y0() throws IOException;

    @NotNull
    InterfaceC62145g beginArray() throws IOException;

    @NotNull
    InterfaceC62145g beginObject() throws IOException;

    @NotNull
    InterfaceC62145g endArray() throws IOException;

    @NotNull
    InterfaceC62145g endObject() throws IOException;

    @NotNull
    /* renamed from: f0 */
    InterfaceC62145g mo193587f0(boolean value) throws IOException;

    @NotNull
    String getPath();

    @NotNull
    /* renamed from: r0 */
    InterfaceC62145g mo193593r0(@NotNull String name) throws IOException;
}

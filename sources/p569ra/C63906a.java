package p569ra;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46462a1;
import org.jetbrains.annotations.NotNull;
import qa.C62143e;
import qa.InterfaceC62145g;

/* compiled from: FileUploadAwareJsonWriter.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000bJ\u0017\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0000H\u0016¢\u0006\u0004\b%\u0010\u000bJ\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010)R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010+R\u0014\u0010/\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, m122960d2 = {"Lra/a;", "Lqa/g;", "wrappedWriter", "<init>", "(Lqa/g;)V", "", "", "Lma/a1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lra/a;", "d", "b", "e", "name", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Lra/a;", "value", "r", "", "x", "(Z)Lra/a;", "", "h", "(D)Lra/a;", "", "l", "(I)Lra/a;", "", "m", "(J)Lra/a;", "Lqa/e;", Defaults.ABLY_VERSION_PARAM, "(Lqa/e;)Lra/a;", "s", "(Lma/a1;)Lra/a;", "g", "", "close", "()V", "Lqa/g;", "", "Ljava/util/Map;", "uploads", "getPath", "()Ljava/lang/String;", "path", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ra.a */
/* loaded from: classes12.dex */
public final class C63906a implements InterfaceC62145g {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC62145g wrappedWriter;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<String, InterfaceC46462a1> uploads;

    public C63906a(@NotNull InterfaceC62145g wrappedWriter) {
        Intrinsics.checkNotNullParameter(wrappedWriter, "wrappedWriter");
        this.wrappedWriter = wrappedWriter;
        this.uploads = new LinkedHashMap();
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C63906a beginArray() throws IOException {
        this.wrappedWriter.beginArray();
        return this;
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C63906a beginObject() throws IOException {
        this.wrappedWriter.beginObject();
        return this;
    }

    @NotNull
    /* renamed from: c */
    public final Map<String, InterfaceC46462a1> m198763c() {
        return this.uploads;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.wrappedWriter.close();
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C63906a endArray() throws IOException {
        this.wrappedWriter.endArray();
        return this;
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public C63906a endObject() throws IOException {
        this.wrappedWriter.endObject();
        return this;
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public C63906a mo193593r0(@NotNull String name) throws IOException {
        Intrinsics.checkNotNullParameter(name, "name");
        this.wrappedWriter.mo193593r0(name);
        return this;
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C63906a mo193581Y0() throws IOException {
        this.wrappedWriter.mo193581Y0();
        return this;
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    public String getPath() {
        return this.wrappedWriter.getPath();
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C63906a mo193580W(double value) throws IOException {
        this.wrappedWriter.mo193580W(value);
        return this;
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C63906a mo193578T(int value) throws IOException {
        this.wrappedWriter.mo193578T(value);
        return this;
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public C63906a mo193577S(long value) throws IOException {
        this.wrappedWriter.mo193577S(value);
        return this;
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public C63906a mo193576D(@NotNull String value) throws IOException {
        Intrinsics.checkNotNullParameter(value, "value");
        this.wrappedWriter.mo193576D(value);
        return this;
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public C63906a mo193575B(@NotNull InterfaceC46462a1 value) throws IOException {
        Intrinsics.checkNotNullParameter(value, "value");
        this.uploads.put(this.wrappedWriter.getPath(), value);
        this.wrappedWriter.mo193581Y0();
        return this;
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public C63906a mo193579U(@NotNull C62143e value) throws IOException {
        Intrinsics.checkNotNullParameter(value, "value");
        this.wrappedWriter.mo193579U(value);
        return this;
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public C63906a mo193587f0(boolean value) throws IOException {
        this.wrappedWriter.mo193587f0(value);
        return this;
    }
}

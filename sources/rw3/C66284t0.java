package rw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;
import rw3.InterfaceC66254n0;

/* compiled from: InlineClassDescriptor.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"T", "", "name", "Lnw3/d;", "primitiveSerializer", "Lpw3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lnw3/d;)Lpw3/f;", "kotlinx-serialization-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rw3.t0 */
/* loaded from: classes11.dex */
public final class C66284t0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: InlineClassDescriptor.kt */
    @Metadata(m122959d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"rw3/t0$a", "Lrw3/n0;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Ljava/lang/Object;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Ljava/lang/Object;", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rw3.t0$a */
    public static final class a<T> implements InterfaceC66254n0<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC56343d<T> f265833a;

        public a(InterfaceC56343d<T> interfaceC56343d) {
            this.f265833a = interfaceC56343d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // rw3.InterfaceC66254n0
        public InterfaceC56343d<?>[] childSerializers() {
            return new InterfaceC56343d[]{this.f265833a};
        }

        @Override // nw3.InterfaceC56341c
        public T deserialize(InterfaceC63335e decoder) {
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            throw new IllegalStateException("unsupported");
        }

        @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
        public InterfaceC61517f getDescriptor() {
            throw new IllegalStateException("unsupported");
        }

        @Override // nw3.InterfaceC56356q
        public void serialize(InterfaceC63336f encoder, T value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            throw new IllegalStateException("unsupported");
        }

        @Override // rw3.InterfaceC66254n0
        public InterfaceC56343d<?>[] typeParametersSerializers() {
            return InterfaceC66254n0.a.m207785a(this);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC61517f m207859a(@NotNull String name, @NotNull InterfaceC56343d<T> primitiveSerializer) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(primitiveSerializer, "primitiveSerializer");
        return new C66279s0(name, new a(primitiveSerializer));
    }
}

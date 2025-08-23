package tw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import rw3.C66209e0;

/* compiled from: JsonElementMarker.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R$\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Ltw3/s;", "", "Lpw3/f;", "descriptor", "<init>", "(Lpw3/f;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)V", "d", "()I", "", "e", "(Lpw3/f;I)Z", "Lrw3/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrw3/e0;", "origin", "value", "b", "Z", "()Z", "isUnmarkedNull", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw3.s */
/* loaded from: classes11.dex */
public final class C74355s {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C66209e0 origin;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean isUnmarkedNull;

    /* compiled from: JsonElementMarker.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tw3.s$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function2<InterfaceC61517f, Integer, Boolean> {
        public a(Object obj) {
            super(2, obj, C74355s.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Boolean invoke(InterfaceC61517f interfaceC61517f, Integer num) {
            return m234288r(interfaceC61517f, num.intValue());
        }

        /* renamed from: r */
        public final Boolean m234288r(InterfaceC61517f p04, int i14) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            return Boolean.valueOf(((C74355s) this.receiver).m234287e(p04, i14));
        }
    }

    public C74355s(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.origin = new C66209e0(descriptor, new a(this));
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsUnmarkedNull() {
        return this.isUnmarkedNull;
    }

    /* renamed from: c */
    public final void m234285c(int index) {
        this.origin.m207671a(index);
    }

    /* renamed from: d */
    public final int m234286d() {
        return this.origin.m207674d();
    }

    /* renamed from: e */
    public final boolean m234287e(InterfaceC61517f descriptor, int index) {
        boolean z14 = !descriptor.mo192115j(index) && descriptor.mo192109d(index).mo192107b();
        this.isUnmarkedNull = z14;
        return z14;
    }
}

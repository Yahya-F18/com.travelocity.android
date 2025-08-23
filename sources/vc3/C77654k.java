package vc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p396l2.C42759h;

/* compiled from: EGDSMapPinType.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0011\u001a\u00020\f8\u0010X\u0090D¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0012"}, m122960d2 = {"Lvc3/k;", "Lvc3/i;", "", IconElement.JSON_PROPERTY_ICON, "Ll2/h;", "ringRadius", "<init>", "(IFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "F", "u", "()F", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "j", "()Z", "hasTail", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: vc3.k */
/* loaded from: classes7.dex */
public final class C77654k extends C77652i {

    /* renamed from: b, reason: from kotlin metadata */
    public final float ringRadius;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean hasTail;

    public /* synthetic */ C77654k(int i14, float f14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, f14);
    }

    @Override // vc3.AbstractC77646c
    /* renamed from: j, reason: from getter */
    public boolean getHasTail() {
        return this.hasTail;
    }

    /* renamed from: u, reason: from getter */
    public final float getRingRadius() {
        return this.ringRadius;
    }

    public C77654k(int i14, float f14) {
        super(i14);
        this.ringRadius = f14;
    }

    public /* synthetic */ C77654k(int i14, float f14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, (i15 & 2) != 0 ? C42759h.INSTANCE.m134772c() : f14, null);
    }
}

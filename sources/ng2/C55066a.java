package ng2;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: OffersDetailScreenContent.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00128\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lng2/a;", "", "<init>", "()V", "", "px", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)V", "b", "(Ljava/lang/Integer;)V", "", "d", "(F)V", "Law3/e0;", "Lng2/u;", "Law3/e0;", "propertyOffersConfigState_", "Law3/s0;", "Law3/s0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Law3/s0;", "propertyOffersConfigState", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ng2.a */
/* loaded from: classes19.dex */
public final class C55066a {

    /* renamed from: a */
    @NotNull
    public static final C55066a f217882a = new C55066a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC5597e0<PropertyOffersConfigState> propertyOffersConfigState_;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC5625s0<PropertyOffersConfigState> propertyOffersConfigState;

    /* renamed from: d */
    public static final int f217885d;

    static {
        InterfaceC5597e0<PropertyOffersConfigState> interfaceC5597e0M25784a = C5629u0.m25784a(new PropertyOffersConfigState(0, 0.0f, 0, 7, null));
        propertyOffersConfigState_ = interfaceC5597e0M25784a;
        propertyOffersConfigState = C5608k.m25678b(interfaceC5597e0M25784a);
        f217885d = 8;
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC5625s0<PropertyOffersConfigState> m171311a() {
        return propertyOffersConfigState;
    }

    /* renamed from: b */
    public final void m171312b(Integer px4) {
        PropertyOffersConfigState value;
        if (px4 != null) {
            InterfaceC5597e0<PropertyOffersConfigState> interfaceC5597e0 = propertyOffersConfigState_;
            do {
                value = interfaceC5597e0.getValue();
            } while (!interfaceC5597e0.compareAndSet(value, PropertyOffersConfigState.m171388b(value, 0, 0.0f, px4.intValue(), 3, null)));
        }
    }

    /* renamed from: c */
    public final void m171313c(int px4) {
        InterfaceC5597e0<PropertyOffersConfigState> interfaceC5597e0 = propertyOffersConfigState_;
        while (true) {
            PropertyOffersConfigState value = interfaceC5597e0.getValue();
            int i14 = px4;
            if (interfaceC5597e0.compareAndSet(value, PropertyOffersConfigState.m171388b(value, i14, 0.0f, 0, 6, null))) {
                return;
            } else {
                px4 = i14;
            }
        }
    }

    /* renamed from: d */
    public final void m171314d(float px4) {
        InterfaceC5597e0<PropertyOffersConfigState> interfaceC5597e0 = propertyOffersConfigState_;
        while (true) {
            PropertyOffersConfigState value = interfaceC5597e0.getValue();
            float f14 = px4;
            if (interfaceC5597e0.compareAndSet(value, PropertyOffersConfigState.m171388b(value, 0, f14, 0, 5, null))) {
                return;
            } else {
                px4 = f14;
            }
        }
    }
}

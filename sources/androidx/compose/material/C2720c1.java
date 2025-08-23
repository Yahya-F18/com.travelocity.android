package androidx.compose.material;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p002a0.C0007c;
import p002a0.C0010f;
import p002a0.InterfaceC0005a;
import p002a0.InterfaceC0013i;
import p002a0.InterfaceC0018n;
import p396l2.C42759h;

/* compiled from: Elevation.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/material/c1;", "", "<init>", "()V", "La0/i;", "interaction", "Lv/i;", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La0/i;)Lv/i;", "b", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.c1 */
/* loaded from: classes.dex */
public final class C2720c1 {

    /* renamed from: a */
    @NotNull
    public static final C2720c1 f14244a = new C2720c1();

    /* renamed from: a */
    public final InterfaceC76910i<C42759h> m10694a(@NotNull InterfaceC0013i interaction) {
        if ((interaction instanceof InterfaceC0018n.b) || (interaction instanceof InterfaceC0005a.b) || (interaction instanceof C0010f) || (interaction instanceof C0007c)) {
            return C2726d1.f14467a;
        }
        return null;
    }

    /* renamed from: b */
    public final InterfaceC76910i<C42759h> m10695b(@NotNull InterfaceC0013i interaction) {
        if (!(interaction instanceof InterfaceC0018n.b) && !(interaction instanceof InterfaceC0005a.b)) {
            if (interaction instanceof C0010f) {
                return C2726d1.f14469c;
            }
            if (interaction instanceof C0007c) {
                return C2726d1.f14468b;
            }
            return null;
        }
        return C2726d1.f14468b;
    }
}

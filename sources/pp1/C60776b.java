package pp1;

import com.expedia.account.signin.viewmodel.MFADialogViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sb3.EnumC68191p;

/* compiled from: SmartFormUtils.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lpp1/b;", "", "<init>", "()V", "", "variant", "Lsb3/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lsb3/p;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pp1.b */
/* loaded from: classes18.dex */
public final class C60776b {

    /* renamed from: a */
    @NotNull
    public static final C60776b f241856a = new C60776b();

    @NotNull
    /* renamed from: a */
    public final EnumC68191p m189811a(@NotNull String variant) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        int iHashCode = variant.hashCode();
        if (iHashCode != -1282431251) {
            if (iHashCode != 82939) {
                if (iHashCode == 66081660 && variant.equals(MFADialogViewModel.EMAIL)) {
                    return EnumC68191p.f272826n;
                }
            } else if (variant.equals("TEL")) {
                return EnumC68191p.f272822j;
            }
        } else if (variant.equals("NUMERIC")) {
            return EnumC68191p.f272823k;
        }
        return EnumC68191p.f272817e;
    }
}

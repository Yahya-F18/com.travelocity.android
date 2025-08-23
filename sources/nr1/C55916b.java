package nr1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q11.EnumC61830d;
import q11.Event;
import q11.Experience;
import q11.GuestChoicePresented;
import q11.ProductListItem;

/* compiled from: GuestChoiceV2Events.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lnr1/b;", "", "<init>", "()V", "", "pageName", "Lq11/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lq11/c;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nr1.b */
/* loaded from: classes18.dex */
public final class C55916b {

    /* renamed from: a */
    @NotNull
    public static final C55916b f221885a = new C55916b();

    @NotNull
    /* renamed from: a */
    public final GuestChoicePresented m174478a(@NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return GuestChoicePresented.INSTANCE.m192933a(new Event(null, null, null, null, null, null, 63, null), new Experience(pageName)).m192932b(new ProductListItem[]{new ProductListItem(EnumC61830d.f245873d)}).m192931a();
    }
}

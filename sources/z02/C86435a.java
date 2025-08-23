package z02;

import a12.EnumC0110d;
import androidx.compose.material.EnumC2743g2;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.p063eg.clickstream.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p01.Experience;
import p01.FormLinkSelected;
import tz2.InterfaceC74590v;
import w01.FormPresented;

/* compiled from: EGShareSheetTracker.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u00138\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lz02/a;", "", "Ltz2/v;", "tacking", "<init>", "(Ltz2/v;)V", "La12/d;", TripTakeOverBottomSheetBlock.TripTakeOverBottomSheetBlockVM.DEEPLINK_ACTION_FLAG_VALUE, "", "b", "(La12/d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "Landroidx/compose/material/g2;", "currentValue", "d", "(Landroidx/compose/material/g2;)V", "Lcom/eg/clickstream/Event;", "event", "", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/eg/clickstream/Event;Ljava/lang/String;)V", "Ltz2/v;", "Ljava/lang/String;", "getPageName", "()Ljava/lang/String;", "pageName", "eg-share-sheet_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z02.a */
/* loaded from: classes19.dex */
public final class C86435a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tacking;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String pageName;

    public C86435a(@NotNull InterfaceC74590v tacking) {
        Intrinsics.checkNotNullParameter(tacking, "tacking");
        this.tacking = tacking;
        this.pageName = "App.Hotel.Infosite.EGShareSheet";
    }

    /* renamed from: a */
    public final void m271215a(Event event, String serverPayload) {
        this.tacking.track(event, serverPayload);
    }

    /* renamed from: b */
    public final void m271216b(@NotNull EnumC0110d share) {
        Intrinsics.checkNotNullParameter(share, "share");
        FormLinkSelected formLinkSelected = new FormLinkSelected(new p01.Event(null, null, null, this.pageName + ".Share." + share.name() + ".Click", null, 23, null), new Experience(this.pageName, null, 2, null));
        String strName = share.name();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(strName);
        sb4.append(" Click");
        m271215a(formLinkSelected, sb4.toString());
    }

    /* renamed from: c */
    public final void m271217c() {
        m271215a(new FormLinkSelected(new p01.Event(null, null, null, this.pageName + ".Share.Close.Click", null, 23, null), new Experience(this.pageName, null, 2, null)), "Close Button Click");
    }

    /* renamed from: d */
    public final void m271218d(@NotNull EnumC2743g2 currentValue) {
        Intrinsics.checkNotNullParameter(currentValue, "currentValue");
        if (currentValue == EnumC2743g2.Hidden) {
            return;
        }
        m271215a(new FormPresented(new w01.Event(null, null, null, this.pageName + ".Display", null, 23, null), new w01.Experience(this.pageName, null, 2, null)), "EGShareSheet Display");
    }
}

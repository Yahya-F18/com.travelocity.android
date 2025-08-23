package kg3;

import android.content.Context;
import com.expedia.bookings.androidcommon.action.DeepLinkAction;
import com.expedia.bookings.androidcommon.action.EGActionHandler;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ly1.EnumC45615c;
import ly1.InterfaceC45644m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationTavelGuideActionHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lkg3/a;", "", "Lcom/expedia/bookings/androidcommon/action/EGActionHandler;", "egActionHandler", "<init>", "(Lcom/expedia/bookings/androidcommon/action/EGActionHandler;)V", "Landroid/content/Context;", "activityContext", "Lly1/m0;", "b", "(Landroid/content/Context;)Lly1/m0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/expedia/bookings/androidcommon/action/EGActionHandler;", "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kg3.a */
/* loaded from: classes6.dex */
public final class C40467a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EGActionHandler egActionHandler;

    /* compiled from: DestinationTavelGuideActionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"kg3/a$a", "Lly1/m0;", "Lly1/c;", "target", "", "uri", "", "onLinkClicked", "(Lly1/c;Ljava/lang/String;)V", "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kg3.a$a */
    public static final class a implements InterfaceC45644m0 {

        /* renamed from: b */
        public final /* synthetic */ Context f157405b;

        public a(Context context) {
            this.f157405b = context;
        }

        @Override // ly1.InterfaceC45644m0
        public void onLinkClicked(EnumC45615c target, String uri) {
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(uri, "uri");
            C40467a.this.egActionHandler.handleAction(new DeepLinkAction(uri, new SDUIAnalytics("", "", (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null)), this.f157405b, null, null);
        }
    }

    public C40467a(@NotNull EGActionHandler egActionHandler) {
        Intrinsics.checkNotNullParameter(egActionHandler, "egActionHandler");
        this.egActionHandler = egActionHandler;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC45644m0 m121497b(@NotNull Context activityContext) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        return new a(activityContext);
    }
}

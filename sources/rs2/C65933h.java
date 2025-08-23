package rs2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.utils.ShoppingGraphqlBatchingKeys;
import hf1.VideoMuteSelected;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lf1.VideoPauseSelected;
import lf3.AbstractC43826c;
import of1.VideoPlaySelected;
import org.jetbrains.annotations.NotNull;
import pf1.VideoPlaybackUpdated;
import se1.Event;
import se1.Experience;
import se1.ProductListItem;
import se1.VideoBufferingInitiated;
import se1.VideoListItem;
import sf1.VideoReplaySelected;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import yf1.VideoUnmuteSelected;

/* compiled from: ClickStreamUtils.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0005\u001a7\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\r\u001a/\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u000f\u0010\r\u001a/\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\r\u001a/\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\r\u001a7\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a7\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llf3/c;", "egdsTeamControlElementType", "Ltz2/w;", "trackingProvider", "", "pageName", "productId", "", "searchProductPosition", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Llf3/c;Ltz2/w;Ljava/lang/String;Ljava/lang/String;I)V", "e", "(Ltz2/w;Ljava/lang/String;Ljava/lang/String;I)V", "d", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "", "percentage", PhoneLaunchActivity.TAG, "(Ltz2/w;Ljava/lang/String;Ljava/lang/String;ID)V", "b", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rs2.h */
/* loaded from: classes2.dex */
public final class C65933h {
    /* renamed from: a */
    public static final void m206951a(@NotNull AbstractC43826c egdsTeamControlElementType, @NotNull InterfaceC74591w trackingProvider, @NotNull String pageName, @NotNull String productId, int i14) {
        Intrinsics.checkNotNullParameter(egdsTeamControlElementType, "egdsTeamControlElementType");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        if (egdsTeamControlElementType instanceof AbstractC43826c.Pause) {
            m206954d(trackingProvider, pageName, productId, i14);
            return;
        }
        if (egdsTeamControlElementType instanceof AbstractC43826c.Play) {
            m206955e(trackingProvider, pageName, productId, i14);
        } else if (egdsTeamControlElementType instanceof AbstractC43826c.Mute) {
            m206953c(trackingProvider, pageName, productId, i14);
        } else if (egdsTeamControlElementType instanceof AbstractC43826c.UnMute) {
            m206958h(trackingProvider, pageName, productId, i14);
        }
    }

    /* renamed from: b */
    public static final void m206952b(@NotNull InterfaceC74591w trackingProvider, @NotNull String pageName, @NotNull String productId, int i14, double d14) {
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        InterfaceC74590v.a.m234668b(trackingProvider.getTracking(), VideoBufferingInitiated.INSTANCE.m214541a(Event.INSTANCE.m214531a().m214530b(ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH).m214529a(), new Experience(pageName)).m214539b(new ProductListItem[]{ProductListItem.INSTANCE.m214536a().m214533b(productId).m214534c(Integer.valueOf(i14)).m214535d(Boolean.TRUE).m214532a()}).m214540c(new VideoListItem[]{new VideoListItem(Double.valueOf(d14))}).m214538a(), null, 2, null);
    }

    /* renamed from: c */
    public static final void m206953c(InterfaceC74591w interfaceC74591w, String str, String str2, int i14) {
        InterfaceC74590v.a.m234668b(interfaceC74591w.getTracking(), VideoMuteSelected.INSTANCE.m94815a(hf1.Event.INSTANCE.m94807a().m94806b(ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH).m94805a(), new hf1.Experience(str)).m94814b(new hf1.ProductListItem[]{hf1.ProductListItem.INSTANCE.m94812a().m94809b(str2).m94810c(Integer.valueOf(i14)).m94811d(Boolean.TRUE).m94808a()}).m94813a(), null, 2, null);
    }

    /* renamed from: d */
    public static final void m206954d(InterfaceC74591w interfaceC74591w, String str, String str2, int i14) {
        InterfaceC74590v.a.m234668b(interfaceC74591w.getTracking(), VideoPauseSelected.INSTANCE.m137462a(lf1.Event.INSTANCE.m137454a().m137453b(ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH).m137452a(), new lf1.Experience(str)).m137461b(new lf1.ProductListItem[]{lf1.ProductListItem.INSTANCE.m137459a().m137456b(str2).m137457c(Integer.valueOf(i14)).m137458d(Boolean.TRUE).m137455a()}).m137460a(), null, 2, null);
    }

    /* renamed from: e */
    public static final void m206955e(InterfaceC74591w interfaceC74591w, String str, String str2, int i14) {
        InterfaceC74590v.a.m234668b(interfaceC74591w.getTracking(), VideoPlaySelected.INSTANCE.m179509a(of1.Event.INSTANCE.m179501a().m179500b(ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH).m179499a(), new of1.Experience(str)).m179508b(new of1.ProductListItem[]{of1.ProductListItem.INSTANCE.m179506a().m179503b(str2).m179504c(Integer.valueOf(i14)).m179505d(Boolean.TRUE).m179502a()}).m179507a(), null, 2, null);
    }

    /* renamed from: f */
    public static final void m206956f(@NotNull InterfaceC74591w trackingProvider, @NotNull String pageName, @NotNull String productId, int i14, double d14) {
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        InterfaceC74590v.a.m234668b(trackingProvider.getTracking(), VideoPlaybackUpdated.INSTANCE.m187368a(pf1.Event.INSTANCE.m187360a().m187359b(ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH).m187358a(), new pf1.Experience(pageName), new pf1.VideoListItem[]{new pf1.VideoListItem(Double.valueOf(d14))}).m187367b(new pf1.ProductListItem[]{pf1.ProductListItem.INSTANCE.m187365a().m187362b(productId).m187363c(Integer.valueOf(i14)).m187364d(Boolean.TRUE).m187361a()}).m187366a(), null, 2, null);
    }

    /* renamed from: g */
    public static final void m206957g(@NotNull InterfaceC74591w trackingProvider, @NotNull String pageName, @NotNull String productId, int i14) {
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        InterfaceC74590v.a.m234668b(trackingProvider.getTracking(), VideoReplaySelected.INSTANCE.m214628a(sf1.Event.INSTANCE.m214620a().m214619b(ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH).m214618a(), new sf1.Experience(pageName)).m214627b(new sf1.ProductListItem[]{sf1.ProductListItem.INSTANCE.m214625a().m214622b(productId).m214623c(Integer.valueOf(i14)).m214624d(Boolean.TRUE).m214621a()}).m214626a(), null, 2, null);
    }

    /* renamed from: h */
    public static final void m206958h(InterfaceC74591w interfaceC74591w, String str, String str2, int i14) {
        InterfaceC74590v.a.m234668b(interfaceC74591w.getTracking(), VideoUnmuteSelected.INSTANCE.m268165a(yf1.Event.INSTANCE.m268157a().m268156b(ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH).m268155a(), new yf1.Experience(str)).m268164b(new yf1.ProductListItem[]{yf1.ProductListItem.INSTANCE.m268162a().m268159b(str2).m268160c(Integer.valueOf(i14)).m268161d(Boolean.TRUE).m268158a()}).m268163a(), null, 2, null);
    }
}

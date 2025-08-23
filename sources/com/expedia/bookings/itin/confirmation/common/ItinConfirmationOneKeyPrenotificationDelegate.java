package com.expedia.bookings.itin.confirmation.common;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.egcomponents.C9494R;
import com.expedia.bookings.androidcommon.action.OneIdentityPreAnnouncementBannerAction;
import com.expedia.bookings.androidcommon.composer.OneIdentityAnnouncementBannerComposer;
import com.expedia.bookings.androidcommon.uilistitem.OneIdentityPreAnnouncementBannerItem;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationOneKeyPrenotificationDelegate;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: ItinConfirmationOneKeyPrenotificationDelegate.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationOneKeyPrenotificationDelegate;", "Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;", "viewType", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;", "brandNameSource", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "layoutInflater", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "webViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "bannerComposer", "Lcom/expedia/bookings/androidcommon/composer/OneIdentityAnnouncementBannerComposer;", "<init>", "(Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Lcom/expedia/bookings/androidcommon/composer/OneIdentityAnnouncementBannerComposer;)V", "createView", "Landroid/view/View;", LocalState.JSON_PROPERTY_PARENT, "Landroid/view/ViewGroup;", "bindView", "", "view", "item", "", "getViewType", "", "isItemForView", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinConfirmationOneKeyPrenotificationDelegate implements IViewAdapterDelegate {
    public static final int $stable = 8;

    @NotNull
    private final OneIdentityAnnouncementBannerComposer bannerComposer;

    @NotNull
    private final BrandNameSource brandNameSource;

    @NotNull
    private final EGLayoutInflater layoutInflater;

    @NotNull
    private final ItinConfirmationRecyclerViewItemType viewType;

    @NotNull
    private final EGWebViewLauncher webViewLauncher;

    /* compiled from: ItinConfirmationOneKeyPrenotificationDelegate.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.itin.confirmation.common.ItinConfirmationOneKeyPrenotificationDelegate$bindView$1 */
    public static final class C114121 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ OneIdentityPreAnnouncementBannerItem $vm;

        public C114121(OneIdentityPreAnnouncementBannerItem oneIdentityPreAnnouncementBannerItem) {
            this.$vm = oneIdentityPreAnnouncementBannerItem;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(ItinConfirmationOneKeyPrenotificationDelegate itinConfirmationOneKeyPrenotificationDelegate, Context context, Object it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String url = ((OneIdentityPreAnnouncementBannerAction) it).getUrl();
            if (url != null) {
                EGWebViewLauncher.DefaultImpls.launchWebViewActivityWithStringTitle$default(itinConfirmationOneKeyPrenotificationDelegate.webViewLauncher, context, itinConfirmationOneKeyPrenotificationDelegate.brandNameSource.getBrandName(), url, null, false, false, false, false, false, false, 1008, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1562185916, i14, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationOneKeyPrenotificationDelegate.bindView.<anonymous> (ItinConfirmationOneKeyPrenotificationDelegate.kt:39)");
            }
            final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            OneIdentityAnnouncementBannerComposer oneIdentityAnnouncementBannerComposer = ItinConfirmationOneKeyPrenotificationDelegate.this.bannerComposer;
            OneIdentityPreAnnouncementBannerItem oneIdentityPreAnnouncementBannerItem = this.$vm;
            Modifier.Companion companion = Modifier.INSTANCE;
            Map<String, ? extends Object> mapM123590j = C41077t.m123590j();
            interfaceC3048a.mo12271u(-382228933);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(ItinConfirmationOneKeyPrenotificationDelegate.this) | interfaceC3048a.mo12203Q(context);
            final ItinConfirmationOneKeyPrenotificationDelegate itinConfirmationOneKeyPrenotificationDelegate = ItinConfirmationOneKeyPrenotificationDelegate.this;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.itin.confirmation.common.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ItinConfirmationOneKeyPrenotificationDelegate.C114121.invoke$lambda$2$lambda$1(itinConfirmationOneKeyPrenotificationDelegate, context, obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            oneIdentityAnnouncementBannerComposer.BlockContent(oneIdentityPreAnnouncementBannerItem, companion, mapM123590j, (Function1) objMo12199O, interfaceC3048a, 432);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public ItinConfirmationOneKeyPrenotificationDelegate(@NotNull ItinConfirmationRecyclerViewItemType viewType, @NotNull BrandNameSource brandNameSource, @NotNull EGLayoutInflater layoutInflater, @NotNull EGWebViewLauncher webViewLauncher, @NotNull OneIdentityAnnouncementBannerComposer bannerComposer) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        Intrinsics.checkNotNullParameter(bannerComposer, "bannerComposer");
        this.viewType = viewType;
        this.brandNameSource = brandNameSource;
        this.layoutInflater = layoutInflater;
        this.webViewLauncher = webViewLauncher;
        this.bannerComposer = bannerComposer;
    }

    @Override // com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate
    public void bindView(@NotNull View view, @NotNull Object item) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        ((ComposeView) view).setContent(C76975c.m241306c(-1562185916, true, new C114121((OneIdentityPreAnnouncementBannerItem) item)));
    }

    @Override // com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate
    @NotNull
    public View createView(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = this.layoutInflater.inflate(C9494R.layout.compose_view_container, parent, false);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
        ((ComposeView) viewInflate).setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        return viewInflate;
    }

    @Override // com.expedia.bookings.itin.common.recyclerview.RecyclerViewAdapterDelegate
    public int getViewType() {
        return this.viewType.getValue();
    }

    @Override // com.expedia.bookings.itin.common.recyclerview.RecyclerViewAdapterDelegate
    public boolean isItemForView(@NotNull Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item instanceof OneIdentityPreAnnouncementBannerItem;
    }
}

package br2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.ArrayList;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UiPrimaryButton;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.dl3;
import org.jetbrains.annotations.NotNull;
import p813zj.QuickAccessButtons;
import p813zj.QuickAccessFooter;
import p813zj.ShoppingSortAndFilterFooter;
import p813zj.SortAndFilterModalFooter;
import p813zj.UiFloatingActionButton;

/* compiled from: ShoppingSortAndFilterFooterExtensions.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\r\u0010\t\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\u000b\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0013\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0015\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016\"\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u0003*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lzj/fa;", "", "quickFilterIndex", "Lbr2/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lzj/fa;I)Lbr2/i;", "", "d", "(Lzj/fa;I)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lzj/fa;", PhoneLaunchActivity.TAG, "(Lzj/fa;)Lzj/fa;", "", "isDoneButtonDisabled", "g", "(Lzj/fa;Z)Lzj/fa;", "Lzj/c4;", "newFooter", "h", "(Lzj/c4;Lzj/c4;)Lzj/c4;", "e", "(Lzj/c4;Z)Lzj/c4;", "b", "(Lzj/fa;)Lbr2/i;", "modalApplyAction", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: br2.a */
/* loaded from: classes2.dex */
public final class C6916a {
    @NotNull
    /* renamed from: a */
    public static final ShoppingSortAndFilterFooter m29701a() {
        return new ShoppingSortAndFilterFooter("", new SortAndFilterModalFooter(null, null, null), new QuickAccessFooter(null));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final br2.SortAndFilterApplyAction m29702b(@org.jetbrains.annotations.NotNull p813zj.ShoppingSortAndFilterFooter r8) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            zj.gc r0 = r8.getSortAndFilterModalFooter()
            java.util.List r0 = r0.m275395c()
            r1 = 0
            if (r0 == 0) goto L4c
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L16:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L34
            java.lang.Object r2 = r0.next()
            r3 = r2
            zj.gc$b r3 = (p813zj.SortAndFilterModalFooter.Container) r3
            zj.gc$d r3 = r3.getOnShoppingSortAndFilterDialogContainer()
            if (r3 == 0) goto L2e
            md0.dl3 r3 = r3.getView()
            goto L2f
        L2e:
            r3 = r1
        L2f:
            md0.dl3 r4 = md0.dl3.f189875i
            if (r3 != r4) goto L16
            goto L35
        L34:
            r2 = r1
        L35:
            zj.gc$b r2 = (p813zj.SortAndFilterModalFooter.Container) r2
            if (r2 == 0) goto L4c
            zj.gc$d r0 = r2.getOnShoppingSortAndFilterDialogContainer()
            if (r0 == 0) goto L4c
            zj.gc$a r0 = r0.getApplyAction()
            if (r0 == 0) goto L4c
            zj.ad r0 = r0.getUiFloatingActionButton()
            if (r0 == 0) goto L4c
            goto L5c
        L4c:
            zj.gc r8 = r8.getSortAndFilterModalFooter()
            zj.gc$c r8 = r8.getFallbackApplyAction()
            if (r8 == 0) goto L5b
            zj.ad r0 = r8.getUiFloatingActionButton()
            goto L5c
        L5b:
            r0 = r1
        L5c:
            if (r0 == 0) goto L98
            zj.ad$a r8 = r0.getAction()
            if (r8 == 0) goto L6f
            zj.j8 r8 = r8.getShoppingSortAndFilterAction()
            if (r8 == 0) goto L6f
            zj.j8$a r8 = r8.getAnalytics()
            goto L70
        L6f:
            r8 = r1
        L70:
            java.lang.String r3 = r0.getPrimary()
            java.lang.String r5 = r0.getAccessibility()
            boolean r4 = r0.getDisabled()
            if (r8 == 0) goto L84
            ke.l r0 = r8.getClientSideAnalytics()
            r6 = r0
            goto L85
        L84:
            r6 = r1
        L85:
            if (r8 == 0) goto L91
            zj.nd r8 = r8.getUisPrimeMessages()
            if (r8 == 0) goto L91
            java.util.List r1 = r8.m275781a()
        L91:
            r7 = r1
            br2.i r2 = new br2.i
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
        L98:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br2.C6916a.m29702b(zj.fa):br2.i");
    }

    /* renamed from: c */
    public static final SortAndFilterApplyAction m29703c(@NotNull ShoppingSortAndFilterFooter shoppingSortAndFilterFooter, int i14) {
        UiPrimaryButton uiPrimaryButton;
        UiPrimaryButton.Analytics analytics;
        QuickAccessFooter.QuickAccessFilter quickAccessFilter;
        QuickAccessFooter.OnShoppingSortAndFilterQuickFilter onShoppingSortAndFilterQuickFilter;
        QuickAccessFooter.ApplyAction applyAction;
        Intrinsics.checkNotNullParameter(shoppingSortAndFilterFooter, "<this>");
        List<QuickAccessFooter.QuickAccessFilter> listM274987b = shoppingSortAndFilterFooter.getQuickAccessFooter().m274987b();
        ClientSideAnalytics clientSideAnalytics = null;
        QuickAccessButtons quickAccessButtons = (listM274987b == null || (quickAccessFilter = (QuickAccessFooter.QuickAccessFilter) CollectionsKt.m123365x0(listM274987b, i14)) == null || (onShoppingSortAndFilterQuickFilter = quickAccessFilter.getOnShoppingSortAndFilterQuickFilter()) == null || (applyAction = onShoppingSortAndFilterQuickFilter.getApplyAction()) == null) ? null : applyAction.getQuickAccessButtons();
        if (quickAccessButtons == null || (uiPrimaryButton = quickAccessButtons.getUiPrimaryButton()) == null) {
            return null;
        }
        String primary = uiPrimaryButton.getPrimary();
        String accessibility = uiPrimaryButton.getAccessibility();
        boolean disabled = quickAccessButtons.getDisabled();
        UiPrimaryButton.Action action = uiPrimaryButton.getAction();
        if (action != null && (analytics = action.getAnalytics()) != null) {
            clientSideAnalytics = analytics.getClientSideAnalytics();
        }
        return new SortAndFilterApplyAction(primary, disabled, accessibility, clientSideAnalytics, null, 16, null);
    }

    /* renamed from: d */
    public static final String m29704d(@NotNull ShoppingSortAndFilterFooter shoppingSortAndFilterFooter, int i14) {
        QuickAccessFooter.QuickAccessFilter quickAccessFilter;
        QuickAccessFooter.OnShoppingSortAndFilterQuickFilter onShoppingSortAndFilterQuickFilter;
        Intrinsics.checkNotNullParameter(shoppingSortAndFilterFooter, "<this>");
        List<QuickAccessFooter.QuickAccessFilter> listM274987b = shoppingSortAndFilterFooter.getQuickAccessFooter().m274987b();
        if (listM274987b == null || (quickAccessFilter = (QuickAccessFooter.QuickAccessFilter) CollectionsKt.m123365x0(listM274987b, i14)) == null || (onShoppingSortAndFilterQuickFilter = quickAccessFilter.getOnShoppingSortAndFilterQuickFilter()) == null) {
            return null;
        }
        return onShoppingSortAndFilterQuickFilter.getResultCountLabel();
    }

    /* renamed from: e */
    public static final QuickAccessFooter m29705e(QuickAccessFooter quickAccessFooter, boolean z14) {
        QuickAccessFooter.OnShoppingSortAndFilterQuickFilter onShoppingSortAndFilterQuickFilterM274993b;
        QuickAccessFooter.ApplyAction applyActionM274988b;
        QuickAccessFooter.ApplyAction applyAction;
        QuickAccessFooter.ApplyAction applyAction2;
        List<QuickAccessFooter.QuickAccessFilter> listM274987b = quickAccessFooter.m274987b();
        ArrayList arrayList = null;
        if (listM274987b != null) {
            List<QuickAccessFooter.QuickAccessFilter> list = listM274987b;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            for (QuickAccessFooter.QuickAccessFilter quickAccessFilter : list) {
                QuickAccessFooter.OnShoppingSortAndFilterQuickFilter onShoppingSortAndFilterQuickFilter = quickAccessFilter.getOnShoppingSortAndFilterQuickFilter();
                if (onShoppingSortAndFilterQuickFilter != null) {
                    QuickAccessFooter.OnShoppingSortAndFilterQuickFilter onShoppingSortAndFilterQuickFilter2 = quickAccessFilter.getOnShoppingSortAndFilterQuickFilter();
                    String str = (onShoppingSortAndFilterQuickFilter2 == null || onShoppingSortAndFilterQuickFilter2.getResultCountLabel() == null) ? null : "";
                    QuickAccessFooter.OnShoppingSortAndFilterQuickFilter onShoppingSortAndFilterQuickFilter3 = quickAccessFilter.getOnShoppingSortAndFilterQuickFilter();
                    if (onShoppingSortAndFilterQuickFilter3 == null || (applyAction = onShoppingSortAndFilterQuickFilter3.getApplyAction()) == null) {
                        applyActionM274988b = null;
                    } else {
                        QuickAccessFooter.OnShoppingSortAndFilterQuickFilter onShoppingSortAndFilterQuickFilter4 = quickAccessFilter.getOnShoppingSortAndFilterQuickFilter();
                        QuickAccessButtons quickAccessButtons = (onShoppingSortAndFilterQuickFilter4 == null || (applyAction2 = onShoppingSortAndFilterQuickFilter4.getApplyAction()) == null) ? null : applyAction2.getQuickAccessButtons();
                        Intrinsics.m123812g(quickAccessButtons);
                        applyActionM274988b = QuickAccessFooter.ApplyAction.m274988b(applyAction, null, QuickAccessButtons.m276080b(quickAccessButtons, null, z14, null, 5, null), 1, null);
                    }
                    onShoppingSortAndFilterQuickFilterM274993b = QuickAccessFooter.OnShoppingSortAndFilterQuickFilter.m274993b(onShoppingSortAndFilterQuickFilter, null, applyActionM274988b, str, 1, null);
                } else {
                    onShoppingSortAndFilterQuickFilterM274993b = null;
                }
                arrayList2.add(QuickAccessFooter.QuickAccessFilter.m274998b(quickAccessFilter, null, onShoppingSortAndFilterQuickFilterM274993b, 1, null));
            }
            arrayList = arrayList2;
        }
        return quickAccessFooter.m274986a(arrayList);
    }

    @NotNull
    /* renamed from: f */
    public static final ShoppingSortAndFilterFooter m29706f(@NotNull ShoppingSortAndFilterFooter shoppingSortAndFilterFooter) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(shoppingSortAndFilterFooter, "<this>");
        SortAndFilterModalFooter sortAndFilterModalFooter = shoppingSortAndFilterFooter.getSortAndFilterModalFooter();
        String str = shoppingSortAndFilterFooter.getSortAndFilterModalFooter().getFooterLabel() != null ? "" : null;
        List<SortAndFilterModalFooter.Container> listM275395c = shoppingSortAndFilterFooter.getSortAndFilterModalFooter().m275395c();
        if (listM275395c != null) {
            List<SortAndFilterModalFooter.Container> list = listM275395c;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            for (SortAndFilterModalFooter.Container containerM275402b : list) {
                SortAndFilterModalFooter.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer = containerM275402b.getOnShoppingSortAndFilterDialogContainer();
                if ((onShoppingSortAndFilterDialogContainer != null ? onShoppingSortAndFilterDialogContainer.getView() : null) == dl3.f189875i) {
                    SortAndFilterModalFooter.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer2 = containerM275402b.getOnShoppingSortAndFilterDialogContainer();
                    SortAndFilterModalFooter.ApplyAction applyAction = onShoppingSortAndFilterDialogContainer2 != null ? onShoppingSortAndFilterDialogContainer2.getApplyAction() : null;
                    SortAndFilterModalFooter.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer3 = containerM275402b.getOnShoppingSortAndFilterDialogContainer();
                    containerM275402b = SortAndFilterModalFooter.Container.m275402b(containerM275402b, null, onShoppingSortAndFilterDialogContainer3 != null ? SortAndFilterModalFooter.OnShoppingSortAndFilterDialogContainer.m275408b(onShoppingSortAndFilterDialogContainer3, applyAction != null ? SortAndFilterModalFooter.ApplyAction.m275398b(applyAction, null, UiFloatingActionButton.m274884b(applyAction.getUiFloatingActionButton(), null, null, null, null, false, null, null, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, null), 1, null) : null, null, 2, null) : null, 1, null);
                }
                arrayList2.add(containerM275402b);
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return ShoppingSortAndFilterFooter.m275298b(shoppingSortAndFilterFooter, null, SortAndFilterModalFooter.m275393b(sortAndFilterModalFooter, str, arrayList, null, 4, null), m29705e(shoppingSortAndFilterFooter.getQuickAccessFooter(), false), 1, null);
    }

    @NotNull
    /* renamed from: g */
    public static final ShoppingSortAndFilterFooter m29707g(@NotNull ShoppingSortAndFilterFooter shoppingSortAndFilterFooter, boolean z14) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(shoppingSortAndFilterFooter, "<this>");
        SortAndFilterModalFooter sortAndFilterModalFooter = shoppingSortAndFilterFooter.getSortAndFilterModalFooter();
        String str = shoppingSortAndFilterFooter.getSortAndFilterModalFooter().getFooterLabel() != null ? "" : null;
        List<SortAndFilterModalFooter.Container> listM275395c = shoppingSortAndFilterFooter.getSortAndFilterModalFooter().m275395c();
        if (listM275395c != null) {
            List<SortAndFilterModalFooter.Container> list = listM275395c;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            for (SortAndFilterModalFooter.Container containerM275402b : list) {
                SortAndFilterModalFooter.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer = containerM275402b.getOnShoppingSortAndFilterDialogContainer();
                if ((onShoppingSortAndFilterDialogContainer != null ? onShoppingSortAndFilterDialogContainer.getView() : null) == dl3.f189875i) {
                    SortAndFilterModalFooter.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer2 = containerM275402b.getOnShoppingSortAndFilterDialogContainer();
                    SortAndFilterModalFooter.ApplyAction applyAction = onShoppingSortAndFilterDialogContainer2 != null ? onShoppingSortAndFilterDialogContainer2.getApplyAction() : null;
                    SortAndFilterModalFooter.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer3 = containerM275402b.getOnShoppingSortAndFilterDialogContainer();
                    containerM275402b = SortAndFilterModalFooter.Container.m275402b(containerM275402b, null, onShoppingSortAndFilterDialogContainer3 != null ? SortAndFilterModalFooter.OnShoppingSortAndFilterDialogContainer.m275408b(onShoppingSortAndFilterDialogContainer3, applyAction != null ? SortAndFilterModalFooter.ApplyAction.m275398b(applyAction, null, UiFloatingActionButton.m274884b(applyAction.getUiFloatingActionButton(), null, null, null, null, z14, null, null, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, null), 1, null) : null, null, 2, null) : null, 1, null);
                }
                arrayList2.add(containerM275402b);
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return ShoppingSortAndFilterFooter.m275298b(shoppingSortAndFilterFooter, null, SortAndFilterModalFooter.m275393b(sortAndFilterModalFooter, str, arrayList, null, 4, null), m29705e(shoppingSortAndFilterFooter.getQuickAccessFooter(), z14), 1, null);
    }

    @NotNull
    /* renamed from: h */
    public static final QuickAccessFooter m29708h(@NotNull QuickAccessFooter quickAccessFooter, @NotNull QuickAccessFooter newFooter) {
        QuickAccessFooter.OnShoppingSortAndFilterQuickFilter onShoppingSortAndFilterQuickFilterM274993b;
        QuickAccessFooter.QuickAccessFilter quickAccessFilter;
        QuickAccessFooter.OnShoppingSortAndFilterQuickFilter onShoppingSortAndFilterQuickFilter;
        QuickAccessFooter.QuickAccessFilter quickAccessFilter2;
        QuickAccessFooter.OnShoppingSortAndFilterQuickFilter onShoppingSortAndFilterQuickFilter2;
        Intrinsics.checkNotNullParameter(quickAccessFooter, "<this>");
        Intrinsics.checkNotNullParameter(newFooter, "newFooter");
        List<QuickAccessFooter.QuickAccessFilter> listM274987b = quickAccessFooter.m274987b();
        ArrayList arrayList = null;
        Integer numValueOf = listM274987b != null ? Integer.valueOf(listM274987b.size()) : null;
        List<QuickAccessFooter.QuickAccessFilter> listM274987b2 = newFooter.m274987b();
        boolean zM123810e = Intrinsics.m123810e(numValueOf, listM274987b2 != null ? Integer.valueOf(listM274987b2.size()) : null);
        int i14 = 0;
        if (!zM123810e) {
            return m29705e(quickAccessFooter, false);
        }
        List<QuickAccessFooter.QuickAccessFilter> listM274987b3 = quickAccessFooter.m274987b();
        if (listM274987b3 != null) {
            List<QuickAccessFooter.QuickAccessFilter> list = listM274987b3;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            for (Object obj : list) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                QuickAccessFooter.QuickAccessFilter quickAccessFilter3 = (QuickAccessFooter.QuickAccessFilter) obj;
                QuickAccessFooter.OnShoppingSortAndFilterQuickFilter onShoppingSortAndFilterQuickFilter3 = quickAccessFilter3.getOnShoppingSortAndFilterQuickFilter();
                if (onShoppingSortAndFilterQuickFilter3 != null) {
                    List<QuickAccessFooter.QuickAccessFilter> listM274987b4 = newFooter.m274987b();
                    QuickAccessFooter.ApplyAction applyAction = (listM274987b4 == null || (quickAccessFilter2 = (QuickAccessFooter.QuickAccessFilter) CollectionsKt.m123365x0(listM274987b4, i14)) == null || (onShoppingSortAndFilterQuickFilter2 = quickAccessFilter2.getOnShoppingSortAndFilterQuickFilter()) == null) ? null : onShoppingSortAndFilterQuickFilter2.getApplyAction();
                    List<QuickAccessFooter.QuickAccessFilter> listM274987b5 = newFooter.m274987b();
                    onShoppingSortAndFilterQuickFilterM274993b = QuickAccessFooter.OnShoppingSortAndFilterQuickFilter.m274993b(onShoppingSortAndFilterQuickFilter3, null, applyAction, (listM274987b5 == null || (quickAccessFilter = (QuickAccessFooter.QuickAccessFilter) CollectionsKt.m123365x0(listM274987b5, i14)) == null || (onShoppingSortAndFilterQuickFilter = quickAccessFilter.getOnShoppingSortAndFilterQuickFilter()) == null) ? null : onShoppingSortAndFilterQuickFilter.getResultCountLabel(), 1, null);
                } else {
                    onShoppingSortAndFilterQuickFilterM274993b = null;
                }
                arrayList2.add(QuickAccessFooter.QuickAccessFilter.m274998b(quickAccessFilter3, null, onShoppingSortAndFilterQuickFilterM274993b, 1, null));
                i14 = i15;
            }
            arrayList = arrayList2;
        }
        return quickAccessFooter.m274986a(arrayList);
    }
}

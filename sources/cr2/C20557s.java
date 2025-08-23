package cr2;

import ar2.AbstractC5120c;
import ar2.C5118a;
import ar2.InterfaceC5119b;
import ar2.ResetFilterByIdSelection;
import ar2.TextInputSelection;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingRangeFilterOption;
import p813zj.ShoppingTextInputField;
import p813zj.UisPrimeMessages;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: ShoppingTextInputFieldExtension.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aA\u0010\u0007\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0006*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u000f\u001a\u00020\u000b*\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a+\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lzj/wb;", "Lar2/b;", "action", "", "Lar2/c;", "prevSelections", "Lkotlin/Pair;", PhoneLaunchActivity.TAG, "(Lzj/wb;Lar2/b;Ljava/util/List;)Lkotlin/Pair;", "Ltz2/v;", "tracking", "", "e", "(Lzj/wb;Ltz2/v;)V", "Lzj/e6;", "d", "(Lzj/e6;Ltz2/v;)V", "option", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzj/wb;)Lzj/wb;", "Lar2/l;", "newSelection", "b", "(Ljava/util/List;Lar2/l;)Ljava/util/List;", "selection", "g", "(Lzj/wb;Lar2/l;)Lzj/wb;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lzj/wb;Lar2/l;)Z", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cr2.s */
/* loaded from: classes2.dex */
public final class C20557s {
    /* renamed from: a */
    public static final ShoppingTextInputField m60037a(ShoppingTextInputField shoppingTextInputField) {
        return shoppingTextInputField.m276277a((65407 & 1) != 0 ? shoppingTextInputField.__typename : null, (65407 & 2) != 0 ? shoppingTextInputField.action : null, (65407 & 4) != 0 ? shoppingTextInputField.id : null, (65407 & 8) != 0 ? shoppingTextInputField.label : null, (65407 & 16) != 0 ? shoppingTextInputField.placeholder : null, (65407 & 32) != 0 ? shoppingTextInputField.primary : null, (65407 & 64) != 0 ? shoppingTextInputField.secondary : null, (65407 & 128) != 0 ? shoppingTextInputField.selected : "", (65407 & 256) != 0 ? shoppingTextInputField.typeaheadInfo : null, (65407 & 512) != 0 ? shoppingTextInputField.icon : null, (65407 & 1024) != 0 ? shoppingTextInputField.analytics : null, (65407 & 2048) != 0 ? shoppingTextInputField.multiSelections : null, (65407 & 4096) != 0 ? shoppingTextInputField.autoSuggest : null, (65407 & Segment.SIZE) != 0 ? shoppingTextInputField.textInputReceivers : null, (65407 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? shoppingTextInputField.textInputEmitters : null, (65407 & 32768) != 0 ? shoppingTextInputField.shoppingSortAndFilterCommonFields : null);
    }

    /* renamed from: b */
    public static final List<AbstractC5120c> m60038b(List<? extends AbstractC5120c> list, TextInputSelection textInputSelection) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            AbstractC5120c abstractC5120c = (AbstractC5120c) obj;
            if (!(abstractC5120c instanceof TextInputSelection) || !Intrinsics.m123810e(((TextInputSelection) abstractC5120c).getField().getId(), textInputSelection.getField().getId())) {
                arrayList.add(obj);
            }
        }
        List<AbstractC5120c> listT1 = CollectionsKt.m123358t1(arrayList);
        String selected = textInputSelection.getField().getSelected();
        if (selected != null && !StringsKt.m130339n0(selected)) {
            listT1.add(textInputSelection);
        }
        return listT1;
    }

    /* renamed from: c */
    public static final boolean m60039c(ShoppingTextInputField shoppingTextInputField, TextInputSelection textInputSelection) {
        return Intrinsics.m123810e(shoppingTextInputField.getId(), textInputSelection.getField().getId());
    }

    /* renamed from: d */
    public static final void m60040d(@NotNull ShoppingRangeFilterOption shoppingRangeFilterOption, @NotNull InterfaceC74590v tracking) {
        String referrerId;
        Map<String, String> mapM123590j;
        List<UisPrimeMessages.UisPrimeMessage> listM275781a;
        Intrinsics.checkNotNullParameter(shoppingRangeFilterOption, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        ShoppingRangeFilterOption.Analytics analytics = shoppingRangeFilterOption.getAnalytics();
        UisPrimeMessages uisPrimeMessages = analytics != null ? analytics.getUisPrimeMessages() : null;
        ShoppingRangeFilterOption.Analytics analytics2 = shoppingRangeFilterOption.getAnalytics();
        ClientSideAnalytics clientSideAnalytics = analytics2 != null ? analytics2.getClientSideAnalytics() : null;
        if (clientSideAnalytics == null || (referrerId = clientSideAnalytics.getReferrerId()) == null) {
            referrerId = "";
        }
        String linkName = clientSideAnalytics != null ? clientSideAnalytics.getLinkName() : null;
        String strValueOf = String.valueOf(clientSideAnalytics != null ? clientSideAnalytics.getEventType() : null);
        if (uisPrimeMessages == null || (listM275781a = uisPrimeMessages.m275781a()) == null || (mapM123590j = C20539a.m59950a(listM275781a)) == null) {
            mapM123590j = C41077t.m123590j();
        }
        tracking.trackEvent(referrerId, linkName, strValueOf, mapM123590j);
    }

    /* renamed from: e */
    public static final void m60041e(@NotNull ShoppingTextInputField shoppingTextInputField, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(shoppingTextInputField, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        String selected = shoppingTextInputField.getSelected();
        if (selected == null || StringsKt.m130339n0(selected)) {
            return;
        }
        ClientSideAnalytics clientSideAnalytics = shoppingTextInputField.getAnalytics().getClientSideAnalytics();
        C68042r.m213549l(tracking, new ClientSideAnalytics(clientSideAnalytics.getLinkName() + shoppingTextInputField.getSelected(), clientSideAnalytics.getReferrerId() + shoppingTextInputField.getSelected(), clientSideAnalytics.getEventType()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v5, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v6, types: [T, java.util.List] */
    @NotNull
    /* renamed from: f */
    public static final Pair<ShoppingTextInputField, List<AbstractC5120c>> m60042f(ShoppingTextInputField shoppingTextInputField, @NotNull InterfaceC5119b action, @NotNull List<? extends AbstractC5120c> prevSelections) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(prevSelections, "prevSelections");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f160328d = prevSelections;
        if (shoppingTextInputField != null) {
            AbstractC5120c selection = action.getSelection();
            if (selection instanceof C5118a) {
                shoppingTextInputField = m60037a(shoppingTextInputField);
                objectRef.f160328d = C41063f.m123527n();
            } else if (selection instanceof TextInputSelection) {
                TextInputSelection textInputSelection = (TextInputSelection) selection;
                shoppingTextInputField = m60043g(shoppingTextInputField, textInputSelection);
                objectRef.f160328d = m60038b(prevSelections, textInputSelection);
            } else if (selection instanceof ResetFilterByIdSelection) {
                ResetFilterByIdSelection resetFilterByIdSelection = (ResetFilterByIdSelection) selection;
                if (Intrinsics.m123810e(shoppingTextInputField.getId(), resetFilterByIdSelection.getId())) {
                    shoppingTextInputField = m60037a(shoppingTextInputField);
                }
                ?? arrayList = new ArrayList();
                for (Object obj : prevSelections) {
                    AbstractC5120c abstractC5120c = (AbstractC5120c) obj;
                    if (!(abstractC5120c instanceof TextInputSelection) || !Intrinsics.m123810e(((TextInputSelection) abstractC5120c).getField().getId(), resetFilterByIdSelection.getId())) {
                        arrayList.add(obj);
                    }
                }
                objectRef.f160328d = arrayList;
            }
        } else {
            shoppingTextInputField = null;
        }
        return new Pair<>(shoppingTextInputField, objectRef.f160328d);
    }

    /* renamed from: g */
    public static final ShoppingTextInputField m60043g(ShoppingTextInputField shoppingTextInputField, TextInputSelection textInputSelection) {
        return m60039c(shoppingTextInputField, textInputSelection) ? shoppingTextInputField.m276277a((65407 & 1) != 0 ? shoppingTextInputField.__typename : null, (65407 & 2) != 0 ? shoppingTextInputField.action : null, (65407 & 4) != 0 ? shoppingTextInputField.id : null, (65407 & 8) != 0 ? shoppingTextInputField.label : null, (65407 & 16) != 0 ? shoppingTextInputField.placeholder : null, (65407 & 32) != 0 ? shoppingTextInputField.primary : null, (65407 & 64) != 0 ? shoppingTextInputField.secondary : null, (65407 & 128) != 0 ? shoppingTextInputField.selected : textInputSelection.getField().getSelected(), (65407 & 256) != 0 ? shoppingTextInputField.typeaheadInfo : null, (65407 & 512) != 0 ? shoppingTextInputField.icon : null, (65407 & 1024) != 0 ? shoppingTextInputField.analytics : null, (65407 & 2048) != 0 ? shoppingTextInputField.multiSelections : textInputSelection.getField().m276284i(), (65407 & 4096) != 0 ? shoppingTextInputField.autoSuggest : null, (65407 & Segment.SIZE) != 0 ? shoppingTextInputField.textInputReceivers : null, (65407 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? shoppingTextInputField.textInputEmitters : null, (65407 & 32768) != 0 ? shoppingTextInputField.shoppingSortAndFilterCommonFields : null) : shoppingTextInputField;
    }
}

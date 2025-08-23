package rw1;

import a03.InterfaceC0087n;
import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import bk0.ViewMetadata;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import kotlin.C88643b;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import p580rm.UniversalProfileSettingsQuery;
import rw1.InterfaceC66098b0;
import sw1.AbstractC70070z;
import sw1.C70046b0;
import sw1.InterfaceC70044a0;
import tm.UniversalProfileDeletePhoneNumberButton;
import tm.UniversalProfileLoginInformationSettingsMessagingCard;
import tz2.AbstractC74587s;
import tz2.C74588t;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import wz2.EnumC81214a;

/* compiled from: SettingsViewModel.kt */
@Metadata(m122959d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u00042\u00020\u00052\u00020\u0006B5\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J6\u0010\u001e\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0097\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ@\u0010\"\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010!\u001a\u0004\u0018\u00010 H\u0096\u0001¢\u0006\u0004\b\"\u0010#J\u0018\u0010&\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$H\u0096\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0013H\u0096\u0001¢\u0006\u0004\b(\u0010)J \u0010-\u001a\u00020\u00132\u0006\u0010%\u001a\u00020*2\u0006\u0010,\u001a\u00020+H\u0096\u0001¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0013H\u0096\u0001¢\u0006\u0004\b/\u0010)J\u0010\u00100\u001a\u00020\u0013H\u0096\u0001¢\u0006\u0004\b0\u0010)J\u0010\u00101\u001a\u00020\u0013H\u0096\u0001¢\u0006\u0004\b1\u0010)J\u0019\u00104\u001a\u00020\u00132\b\u00103\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b4\u00105R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020A0@8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER \u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030H0G8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bI\u0010JR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020L0G8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bM\u0010J¨\u0006O"}, m122960d2 = {"Lrw1/x0;", "Landroidx/lifecycle/d1;", "La03/n;", "Lrm/i$b;", "Lrw1/c0;", "Lsw1/a0;", "Lrw1/a0;", "queryViewModel", "Lsw1/b0;", "bottomSheetViewModel", "settingsBaseActionHandler", "Ltz2/w;", "trackingProvider", "Ltz2/u;", "telemetryProvider", "<init>", "(La03/n;Lsw1/b0;Lrw1/c0;Ltz2/w;Ltz2/u;)V", "Ltm/ba;", "card", "", "v1", "(Ltm/ba;)V", "Lma/y0;", "query", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", "isForced", "L2", "(Lma/y0;Lwz2/a;Luz2/f;Z)V", "Lbk0/d;", "viewMetaData", "w", "(Lma/y0;Lwz2/a;Luz2/f;ZLbk0/d;)V", "Lrw1/b0;", "action", "handle", "(Lrw1/b0;)V", "J", "()V", "Ltm/h6$a;", "Lmd0/u40;", "contextInput", "j2", "(Ltm/h6$a;Lmd0/u40;)V", "n2", "a3", "o1", "Ltm/ba$c;", "sheet", "p3", "(Ltm/ba$c;)V", "d", "La03/n;", "e", "Lsw1/b0;", PhoneLaunchActivity.TAG, "Lrw1/c0;", "g", "Ltz2/w;", "h", "Ltz2/u;", "Law3/i0;", "", "i", "Law3/i0;", "o3", "()Law3/i0;", "toastMessages", "Law3/s0;", "Luz2/d;", "getState", "()Law3/s0;", "state", "Lsw1/z;", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "sheetState", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rw1.x0 */
/* loaded from: classes18.dex */
public final class C66142x0 extends AbstractC4086d1 implements InterfaceC0087n<UniversalProfileSettingsQuery.Data>, InterfaceC66100c0, InterfaceC70044a0, InterfaceC66096a0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<UniversalProfileSettingsQuery.Data> queryViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C70046b0 bottomSheetViewModel;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC66100c0 settingsBaseActionHandler;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74591w trackingProvider;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetryProvider;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<String> toastMessages;

    public C66142x0(@NotNull InterfaceC0087n<UniversalProfileSettingsQuery.Data> queryViewModel, @NotNull C70046b0 bottomSheetViewModel, @NotNull InterfaceC66100c0 settingsBaseActionHandler, @NotNull InterfaceC74591w trackingProvider, @NotNull InterfaceC74589u telemetryProvider) {
        Intrinsics.checkNotNullParameter(queryViewModel, "queryViewModel");
        Intrinsics.checkNotNullParameter(bottomSheetViewModel, "bottomSheetViewModel");
        Intrinsics.checkNotNullParameter(settingsBaseActionHandler, "settingsBaseActionHandler");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        this.queryViewModel = queryViewModel;
        this.bottomSheetViewModel = bottomSheetViewModel;
        this.settingsBaseActionHandler = settingsBaseActionHandler;
        this.trackingProvider = trackingProvider;
        this.telemetryProvider = telemetryProvider;
        this.toastMessages = bottomSheetViewModel.m218566p3();
    }

    @Override // sw1.InterfaceC70044a0
    /* renamed from: J */
    public void mo207413J() {
        this.bottomSheetViewModel.mo207413J();
    }

    @Override // a03.InterfaceC0087n
    @Deprecated
    /* renamed from: L2 */
    public void mo241L2(@NotNull InterfaceC46510y0<UniversalProfileSettingsQuery.Data> query, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, boolean isForced) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        this.queryViewModel.mo241L2(query, cacheStrategy, fetchStrategy, isForced);
    }

    @Override // sw1.InterfaceC70043a
    /* renamed from: a3 */
    public void mo207414a3() {
        this.bottomSheetViewModel.mo207414a3();
    }

    @Override // sw1.InterfaceC70044a0
    @NotNull
    /* renamed from: d1 */
    public InterfaceC5625s0<AbstractC70070z> mo207415d1() {
        return this.bottomSheetViewModel.mo207415d1();
    }

    @Override // a03.InterfaceC0087n
    @NotNull
    public InterfaceC5625s0<AbstractC76863d<UniversalProfileSettingsQuery.Data>> getState() {
        return this.queryViewModel.getState();
    }

    @Override // rw1.InterfaceC66100c0
    public void handle(@NotNull InterfaceC66098b0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.settingsBaseActionHandler.handle(action);
    }

    @Override // sw1.InterfaceC70043a
    /* renamed from: j2 */
    public void mo207416j2(@NotNull UniversalProfileDeletePhoneNumberButton.Action action, @NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        this.bottomSheetViewModel.mo207416j2(action, contextInput);
    }

    @Override // sw1.InterfaceC70043a
    /* renamed from: n2 */
    public void mo207417n2() {
        this.bottomSheetViewModel.mo207417n2();
    }

    @Override // sw1.InterfaceC70043a
    /* renamed from: o1 */
    public void mo207418o1() {
        this.bottomSheetViewModel.mo207418o1();
    }

    @NotNull
    /* renamed from: o3 */
    public final InterfaceC5605i0<String> m207419o3() {
        return this.toastMessages;
    }

    /* renamed from: p3 */
    public final void m207420p3(UniversalProfileLoginInformationSettingsMessagingCard.Sheet sheet) {
        if ((sheet != null ? sheet.getUniversalProfileDeletePhoneNumberSheet() : null) != null) {
            this.bottomSheetViewModel.m218567q3(sheet.getUniversalProfileDeletePhoneNumberSheet());
        } else {
            C74588t.m234663a(this.telemetryProvider, new AbstractC74587s.Error("SettingsViewModel", "Can't handle UniversalProfileShowSheetAction action", C41076s.m123584f(TuplesKt.m122991a("sheet", String.valueOf(sheet)))));
        }
    }

    @Override // rw1.InterfaceC66105f
    /* renamed from: v1 */
    public void mo207325v1(@NotNull UniversalProfileLoginInformationSettingsMessagingCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        UniversalProfileLoginInformationSettingsMessagingCard.Action action = card.getAction();
        if ((action != null ? action.getUniversalProfileRedirectAction() : null) != null) {
            C88643b.m278525a(C66144y0.m207423c(action.getUniversalProfileRedirectAction()), this.trackingProvider.getTracking());
            this.settingsBaseActionHandler.handle(new InterfaceC66098b0.Redirect(action.getUniversalProfileRedirectAction().getLink()));
            return;
        }
        if ((action != null ? action.getUniversalProfileShowSheetAction() : null) != null) {
            C88643b.m278525a(C66144y0.m207424d(action.getUniversalProfileShowSheetAction()), this.trackingProvider.getTracking());
            m207420p3(card.getSheet());
            return;
        }
        if ((action != null ? action.getUniversalProfileUpdatePhoneAction() : null) == null) {
            C74588t.m234663a(this.telemetryProvider, new AbstractC74587s.Error("SettingsViewModel", "Can't handle unknown action", C41076s.m123584f(TuplesKt.m122991a("action", String.valueOf(card.getAction())))));
        } else {
            C88643b.m278529e(C66144y0.m207426f(action.getUniversalProfileUpdatePhoneAction()), this.trackingProvider.getTracking());
            this.settingsBaseActionHandler.handle(InterfaceC66098b0.b.f265455a);
        }
    }

    @Override // a03.InterfaceC0087n
    /* renamed from: w */
    public void mo242w(@NotNull InterfaceC46510y0<UniversalProfileSettingsQuery.Data> query, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, boolean isForced, ViewMetadata viewMetaData) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        this.queryViewModel.mo242w(query, cacheStrategy, fetchStrategy, isForced, viewMetaData);
    }
}

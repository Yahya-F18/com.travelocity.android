package com.expedia.bookings.vac;

import android.content.SharedPreferences;
import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.deeplink.TripCollaborationDeepLink;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.vac.VacTripCollaborationUiState;
import com.google.gson.C19427e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ConversationContextInput;
import md0.VirtualAgentControlAttributeInput;
import md0.d50;
import md0.g50;
import org.jetbrains.annotations.NotNull;
import tp3.C73923a;
import vx2.ChatOptions;

/* compiled from: TripCollaborationActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010,\u001a\u00020+8\u0006X\u0086D¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u00102\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'8F¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00063"}, m122960d2 = {"Lcom/expedia/bookings/vac/TripCollaborationActivityViewModel;", "Landroidx/lifecycle/d1;", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userStateManager", "<init>", "(Landroid/content/SharedPreferences;Lcom/expedia/bookings/platformfeatures/user/UserState;)V", "Lcom/expedia/bookings/deeplink/TripCollaborationDeepLink;", "tripCollaborationDeepLink", "", "setUiState", "(Lcom/expedia/bookings/deeplink/TripCollaborationDeepLink;)V", "", "t", "onError", "(Ljava/lang/Throwable;)V", "", "", "getList", "()Ljava/util/List;", "", "isUserOnBoarded", "()Z", "addToListAndSave", "()V", "", "list", "saveList", "(Ljava/util/List;)V", "Landroid/content/SharedPreferences;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "getPosInfoProvider", "()Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "setPosInfoProvider", "(Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;)V", "Law3/e0;", "Lcom/expedia/bookings/vac/VacTripCollaborationUiState;", "_uiState", "Law3/e0;", "", "onBoardedUserList", "Ljava/lang/String;", "getOnBoardedUserList", "()Ljava/lang/String;", "getUiState", "()Law3/e0;", "uiState", "vac_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TripCollaborationActivityViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;
    private InterfaceC5597e0<VacTripCollaborationUiState> _uiState;

    @NotNull
    private final String onBoardedUserList;
    public IPOSInfoProvider posInfoProvider;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final UserState userStateManager;

    public TripCollaborationActivityViewModel(@NotNull SharedPreferences sharedPreferences, @NotNull UserState userStateManager) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        this.sharedPreferences = sharedPreferences;
        this.userStateManager = userStateManager;
        this.onBoardedUserList = "onBoardedUserList";
    }

    public final void addToListAndSave() {
        String expediaUserId = this.userStateManager.getExpediaUserId();
        Long lQ = expediaUserId != null ? StringsKt.m130275q(expediaUserId) : null;
        List<Long> listT1 = CollectionsKt.m123358t1(getList());
        if (lQ != null) {
            listT1.add(Long.valueOf(lQ.longValue()));
        }
        saveList(listT1);
    }

    @NotNull
    public final List<Long> getList() {
        List<Long> list = (List) new C19427e().m53907m(this.sharedPreferences.getString(this.onBoardedUserList, null), new C73923a<List<? extends Long>>() { // from class: com.expedia.bookings.vac.TripCollaborationActivityViewModel$getList$type$1
        }.getType());
        return list == null ? new ArrayList() : list;
    }

    @NotNull
    public final String getOnBoardedUserList() {
        return this.onBoardedUserList;
    }

    @NotNull
    public final IPOSInfoProvider getPosInfoProvider() {
        IPOSInfoProvider iPOSInfoProvider = this.posInfoProvider;
        if (iPOSInfoProvider != null) {
            return iPOSInfoProvider;
        }
        Intrinsics.m123828w("posInfoProvider");
        return null;
    }

    public final InterfaceC5597e0<VacTripCollaborationUiState> getUiState() {
        return this._uiState;
    }

    public final boolean isUserOnBoarded() {
        String expediaUserId = this.userStateManager.getExpediaUserId();
        Object obj = null;
        Long lQ = expediaUserId != null ? StringsKt.m130275q(expediaUserId) : null;
        Iterator<T> it = getList().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            long jLongValue = ((Number) next).longValue();
            if (lQ != null && lQ.longValue() == jLongValue) {
                obj = next;
                break;
            }
        }
        return ((Long) obj) != null;
    }

    public final void onError(@NotNull Throwable t14) {
        Intrinsics.checkNotNullParameter(t14, "t");
        this._uiState = C5629u0.m25784a(VacTripCollaborationUiState.Error.INSTANCE);
    }

    public final void saveList(@NotNull List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putString(this.onBoardedUserList, new C19427e().m53917x(list));
        editorEdit.apply();
    }

    public final void setPosInfoProvider(@NotNull IPOSInfoProvider iPOSInfoProvider) {
        Intrinsics.checkNotNullParameter(iPOSInfoProvider, "<set-?>");
        this.posInfoProvider = iPOSInfoProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setUiState(TripCollaborationDeepLink tripCollaborationDeepLink) {
        if (tripCollaborationDeepLink == null) {
            this._uiState = C5629u0.m25784a(VacTripCollaborationUiState.Error.INSTANCE);
            return;
        }
        AbstractC46506w0.Companion bVar = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0 = null;
        boolean z14 = false;
        String str = null;
        String str2 = null;
        List list = null;
        this._uiState = C5629u0.m25784a(new VacTripCollaborationUiState.Chat(new ChatOptions(new ConversationContextInput(bVar.m146517a(), abstractC46506w0, bVar.m146518b(tripCollaborationDeepLink.getConversationId()), bVar.m146518b(g50.f191503o), bVar.m146518b(tripCollaborationDeepLink.getParticipantId()), bVar.m146517a(), null, 66, null), d50.valueOf(tripCollaborationDeepLink.getConversationMode()), z14, C41063f.m123530q(new VirtualAgentControlAttributeInput("conversationType", "trip-collaboration"), new VirtualAgentControlAttributeInput("tripId", tripCollaborationDeepLink.getTripId()), new VirtualAgentControlAttributeInput("siteId", String.valueOf(getPosInfoProvider().getSiteId()))), str, str2, list, 116, 0 == true ? 1 : 0), tripCollaborationDeepLink.getTripId()));
    }
}

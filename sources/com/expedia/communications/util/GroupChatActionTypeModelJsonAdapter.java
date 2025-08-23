package com.expedia.communications.util;

import as1.AnalyticsUiState;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19435m;
import com.google.gson.C19437o;
import com.google.gson.InterfaceC19431i;
import com.google.gson.InterfaceC19432j;
import com.google.gson.InterfaceC19438p;
import com.google.gson.InterfaceC19439q;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import qs1.InterfaceC63011t;

/* compiled from: GenericUtil.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\f\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0011\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/communications/util/GroupChatActionTypeModelJsonAdapter;", "Lcom/google/gson/j;", "Lqs1/t;", "Lcom/google/gson/q;", "<init>", "()V", "Lcom/google/gson/k;", TypeaheadConstants.RESPONSE_FORMAT, "Ljava/lang/reflect/Type;", "typeOfT", "Lcom/google/gson/i;", "context", "deserialize", "(Lcom/google/gson/k;Ljava/lang/reflect/Type;Lcom/google/gson/i;)Lqs1/t;", "src", "typeOfSrc", "Lcom/google/gson/p;", "serialize", "(Lqs1/t;Ljava/lang/reflect/Type;Lcom/google/gson/p;)Lcom/google/gson/k;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
final class GroupChatActionTypeModelJsonAdapter implements InterfaceC19432j<InterfaceC63011t>, InterfaceC19439q<InterfaceC63011t> {
    @Override // com.google.gson.InterfaceC19432j
    @NotNull
    public InterfaceC63011t deserialize(AbstractC19433k json, Type typeOfT, InterfaceC19431i context) {
        C19437o c19437oM53968G;
        C19437o c19437oM53968G2;
        C19435m c19435mM53956k = json != null ? json.m53956k() : null;
        String strMo53949o = (c19435mM53956k == null || (c19437oM53968G2 = c19435mM53956k.m53968G("tripId")) == null) ? null : c19437oM53968G2.mo53949o();
        if (strMo53949o == null) {
            strMo53949o = "";
        }
        if (strMo53949o.length() > 0) {
            return new InterfaceC63011t.CreateTripInvite(strMo53949o);
        }
        String strMo53949o2 = (c19435mM53956k == null || (c19437oM53968G = c19435mM53956k.m53968G("deeplink")) == null) ? null : c19437oM53968G.mo53949o();
        String str = strMo53949o2 != null ? strMo53949o2 : "";
        C19435m c19435mM53967F = c19435mM53956k != null ? c19435mM53956k.m53967F("analytics") : null;
        if (str.length() > 0) {
            return new InterfaceC63011t.TripBoardNavigation(str, c19435mM53967F != null ? (AnalyticsUiState) GenericUtilKt.getDefaultGson().m53901g(c19435mM53967F, AnalyticsUiState.class) : null);
        }
        return InterfaceC63011t.c.f251400a;
    }

    @Override // com.google.gson.InterfaceC19439q
    @NotNull
    public AbstractC19433k serialize(InterfaceC63011t src, Type typeOfSrc, InterfaceC19438p context) {
        C19435m c19435m = new C19435m();
        if (src instanceof InterfaceC63011t.CreateTripInvite) {
            c19435m.m53962A("tripId", ((InterfaceC63011t.CreateTripInvite) src).getTripId());
        }
        if (src instanceof InterfaceC63011t.TripBoardNavigation) {
            InterfaceC63011t.TripBoardNavigation tripBoardNavigation = (InterfaceC63011t.TripBoardNavigation) src;
            c19435m.m53962A("deeplink", tripBoardNavigation.getDeeplink());
            AnalyticsUiState analytics = tripBoardNavigation.getAnalytics();
            if (analytics != null) {
                c19435m.m53972u("analytics", GenericUtilKt.getDefaultGson().m53897D(analytics));
            }
        }
        return c19435m;
    }
}

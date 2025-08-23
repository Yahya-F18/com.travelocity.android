package com.expedia.profile.transformer.action;

import com.expedia.bookings.apollographql.fragment.ClientAnalytics;
import com.expedia.bookings.apollographql.fragment.ProfileExitFlowAPIAction;
import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import com.expedia.bookings.data.sdui.profile.SDUIDeleteAccountAction;
import com.expedia.bookings.data.sdui.transformer.GQLActionTransformer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeleteAccountActionTransformer.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/profile/transformer/action/DeleteAccountActionTransformer;", "Lcom/expedia/bookings/data/sdui/transformer/GQLActionTransformer;", "<init>", "()V", "Lma/m0;", "fragment", "Lcom/expedia/bookings/data/sdui/SDUIAction;", "transform", "(Lma/m0;)Lcom/expedia/bookings/data/sdui/SDUIAction;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class DeleteAccountActionTransformer implements GQLActionTransformer {
    public static final int $stable = 0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.expedia.bookings.data.sdui.transformer.GQLActionTransformer
    public SDUIAction transform(@NotNull InterfaceC46486m0 fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        String str = null;
        Object[] objArr = 0;
        ProfileExitFlowAPIAction profileExitFlowAPIAction = fragment instanceof ProfileExitFlowAPIAction ? (ProfileExitFlowAPIAction) fragment : null;
        if (profileExitFlowAPIAction == null) {
            return null;
        }
        ClientAnalytics clientAnalytics = profileExitFlowAPIAction.getClientAnalytics().getClientAnalytics();
        return new SDUIDeleteAccountAction(new SDUIAnalytics(clientAnalytics.getLinkName(), clientAnalytics.getReferrerId(), (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null), str, 2, objArr == true ? 1 : 0);
    }
}

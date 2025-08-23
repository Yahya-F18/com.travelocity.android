package com.expedia.data;

import com.expedia.bookings.platformfeatures.LineOfBusiness;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalLocalProvider.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001d\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Ln0/u1;", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "LocalLobProvider", "Ln0/u1;", "getLocalLobProvider", "()Ln0/u1;", "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UniversalLocalProviderKt {

    @NotNull
    private static final AbstractC53500u1<LineOfBusiness> LocalLobProvider = C53482q.m167588d(null, new Function0() { // from class: com.expedia.data.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineOfBusiness.NONE;
        }
    }, 1, null);

    @NotNull
    public static final AbstractC53500u1<LineOfBusiness> getLocalLobProvider() {
        return LocalLobProvider;
    }
}

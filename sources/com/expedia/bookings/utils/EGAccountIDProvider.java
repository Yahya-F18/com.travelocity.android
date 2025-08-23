package com.expedia.bookings.utils;

import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGAccountIDProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/utils/EGAccountIDProvider;", "Lcom/expedia/bookings/utils/EGAccountIDSource;", "userStateManager", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;)V", "getEGAccountId", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class EGAccountIDProvider implements EGAccountIDSource {
    public static final int $stable = 8;

    @NotNull
    private final IBaseUserStateManager userStateManager;

    public EGAccountIDProvider(@NotNull IBaseUserStateManager userStateManager) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        this.userStateManager = userStateManager;
    }

    @Override // com.expedia.bookings.utils.EGAccountIDSource
    public String getEGAccountId() {
        String expediaUserId = this.userStateManager.getExpediaUserId();
        if (expediaUserId == null) {
            return null;
        }
        return "egaid:bex:" + expediaUserId;
    }
}

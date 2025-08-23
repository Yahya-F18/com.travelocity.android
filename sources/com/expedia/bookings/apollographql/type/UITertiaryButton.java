package com.expedia.bookings.apollographql.type;

import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ma.C46500t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UITertiaryButton.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/UITertiaryButton;", "", "<init>", "()V", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UITertiaryButton {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final C46500t0 type = new C46500t0.a(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE).m146489b(C41063f.m123530q(EGDSButton.INSTANCE.getType(), EGDSElement.INSTANCE.getType())).m146488a();

    /* compiled from: UITertiaryButton.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/UITertiaryButton$Companion;", "", "<init>", "()V", "Lma/t0;", "type", "Lma/t0;", "getType", "()Lma/t0;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final C46500t0 getType() {
            return UITertiaryButton.type;
        }

        private Companion() {
        }
    }
}

package vr1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStylizedText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.CommunicationCenterBookingUpdateFragment;
import re.CommunicationCenterMessageFragment;

/* compiled from: BookingUpdateExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, m122960d2 = {"Lre/dh$c;", "Lge/c9;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lre/dh$c;)Lge/c9;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vr1.a */
/* loaded from: classes18.dex */
public final class C78264a {
    /* renamed from: a */
    public static final EgdsStylizedText m245829a(@NotNull CommunicationCenterMessageFragment.BookingUpdate bookingUpdate) {
        Intrinsics.checkNotNullParameter(bookingUpdate, "<this>");
        CommunicationCenterBookingUpdateFragment.Attribute attribute = bookingUpdate.getCommunicationCenterBookingUpdateFragment().getAttribute();
        if (attribute != null) {
            return attribute.getEgdsStylizedText();
        }
        return null;
    }

    @NotNull
    /* renamed from: b */
    public static final EgdsStylizedText m245830b(@NotNull CommunicationCenterMessageFragment.BookingUpdate bookingUpdate) {
        Intrinsics.checkNotNullParameter(bookingUpdate, "<this>");
        return bookingUpdate.getCommunicationCenterBookingUpdateFragment().getExistingAttributeValue().getEgdsStylizedText();
    }

    @NotNull
    /* renamed from: c */
    public static final EgdsStylizedText m245831c(@NotNull CommunicationCenterMessageFragment.BookingUpdate bookingUpdate) {
        Intrinsics.checkNotNullParameter(bookingUpdate, "<this>");
        return bookingUpdate.getCommunicationCenterBookingUpdateFragment().getUpdatedAttributeValue().getEgdsStylizedText();
    }
}

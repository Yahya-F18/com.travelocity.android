package aw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hm.EditContactInformationPhoneNumberMutation;
import hm.UpdateChannelsInfoMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommPrefErrorHandler.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Law1/a;", "", "<init>", "()V", "Lhm/b$b;", "data", "", "isError", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lhm/b$b;Z)Z", "Lhm/e$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lhm/e$b;Z)Z", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aw1.a */
/* loaded from: classes18.dex */
public final class C5473a {
    /* renamed from: b */
    public static /* synthetic */ boolean m25229b(C5473a c5473a, EditContactInformationPhoneNumberMutation.Data data, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return c5473a.m25231a(data, z14);
    }

    /* renamed from: d */
    public static /* synthetic */ boolean m25230d(C5473a c5473a, UpdateChannelsInfoMutation.Data data, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return c5473a.m25232c(data, z14);
    }

    /* renamed from: a */
    public final boolean m25231a(@NotNull EditContactInformationPhoneNumberMutation.Data data, boolean isError) {
        Intrinsics.checkNotNullParameter(data, "data");
        return !isError ? data.getEditUniversalProfile().getEditContactInformationPhoneNumber().getUniversalProfileSuccessResponse() != null : data.getEditUniversalProfile().getEditContactInformationPhoneNumber().getUniversalProfileErrorResponse() != null;
    }

    /* renamed from: c */
    public final boolean m25232c(@NotNull UpdateChannelsInfoMutation.Data data, boolean isError) {
        Intrinsics.checkNotNullParameter(data, "data");
        return !isError ? data.getEditUniversalProfile().getEditCommunicationPreference().getUniversalProfileSuccessResponse() != null : data.getEditUniversalProfile().getEditCommunicationPreference().getUniversalProfileErrorResponse() != null;
    }
}

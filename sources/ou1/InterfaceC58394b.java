package ou1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import iu1.ModuleState;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import re.CreditCardApplicationEarlyExitDialog;
import re.CreditCardConsentAndCta;
import re.CreditCardInactivityAndTimeout;

/* compiled from: FormScreenStateHolder.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lou1/b;", "", "", "Liu1/b;", "e", "()Ljava/util/List;", "modules", "Lre/in;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/in;", "consentCta", "Lre/vk;", "b", "()Lre/vk;", "earlyExitDialog", "Lre/oo;", PhoneLaunchActivity.TAG, "()Lre/oo;", "inactivityAndTimeout", "", "isLoading", "()Z", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ou1.b */
/* loaded from: classes18.dex */
public interface InterfaceC58394b {
    /* renamed from: b */
    CreditCardApplicationEarlyExitDialog mo106250b();

    /* renamed from: c */
    CreditCardConsentAndCta mo106251c();

    @NotNull
    /* renamed from: e */
    List<ModuleState> mo106252e();

    /* renamed from: f */
    CreditCardInactivityAndTimeout mo106253f();

    boolean isLoading();
}

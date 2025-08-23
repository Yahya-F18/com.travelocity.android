package m92;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p324iu.InsurtechDialogQuery;
import p390ku.InsurtechDialog;

/* compiled from: InsurtechDialogMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lm92/w;", "", "<init>", "()V", "Liu/a$b;", "Lm92/x;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Liu/a$b;)Lm92/x;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m92.w */
/* loaded from: classes19.dex */
public final class C46454w {

    /* renamed from: a */
    @NotNull
    public static final C46454w f186395a = new C46454w();

    /* renamed from: a */
    public final EnumC46455x m146327a(InsurtechDialogQuery.Data data) {
        InsurtechDialogQuery.InsurtechDialog insurtechDialog;
        InsurtechDialog insurtechDialog2;
        InsurtechDialog.DialogContent dialogContent;
        if (Intrinsics.m123810e((data == null || (insurtechDialog = data.getInsurtechDialog()) == null || (insurtechDialog2 = insurtechDialog.getInsurtechDialog()) == null || (dialogContent = insurtechDialog2.getDialogContent()) == null) ? null : dialogContent.get__typename(), "InsurtechLearnMoreDialogContent")) {
            return EnumC46455x.f186396e;
        }
        return null;
    }
}

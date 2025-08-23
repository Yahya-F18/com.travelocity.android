package ay2;

import android.os.Parcel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ChatbotIntentValueInput;
import mw3.InterfaceC53324a;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChatbotIntentValueInputParceler.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u000b*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lay2/a;", "Lmw3/a;", "Lmd0/oz;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/Parcel;)Lmd0/oz;", "", "flags", "", "b", "(Lmd0/oz;Landroid/os/Parcel;I)V", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ay2.a */
/* loaded from: classes2.dex */
public final class C5720a implements InterfaceC53324a<ChatbotIntentValueInput> {

    /* renamed from: a */
    @NotNull
    public static final C5720a f30366a = new C5720a();

    @NotNull
    /* renamed from: a */
    public ChatbotIntentValueInput m25988a(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        String string2 = parcel.readString();
        return new ChatbotIntentValueInput(string, string2 != null ? string2 : "");
    }

    /* renamed from: b */
    public void m25989b(@NotNull ChatbotIntentValueInput chatbotIntentValueInput, @NotNull Parcel parcel, int i14) {
        Intrinsics.checkNotNullParameter(chatbotIntentValueInput, "<this>");
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(chatbotIntentValueInput.getId());
        parcel.writeString(chatbotIntentValueInput.getValue());
    }
}

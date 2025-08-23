package ur1;

import as1.AbstractC5359b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import gs1.ConversationTopBarDto;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tp3.C73923a;

/* compiled from: JsonUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0000*\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u001c\u0010\t\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\b¨\u0006\n"}, m122960d2 = {"Lgs1/a;", "", "b", "(Lgs1/a;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lgs1/a;", "Lcom/google/gson/e;", "kotlin.jvm.PlatformType", "Lcom/google/gson/e;", "defaultGson", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ur1.s */
/* loaded from: classes18.dex */
public final class C76272s {

    /* renamed from: a */
    public static final C19427e f309426a = new C19428f().m53937e(AbstractC5359b.class, new C76254a()).m53935c();

    /* compiled from: JsonUtils.kt */
    @Metadata(m122959d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m122960d2 = {"ur1/s$a", "Ltp3/a;", "Lgs1/a;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ur1.s$a */
    public static final class a extends C73923a<ConversationTopBarDto> {
    }

    /* renamed from: a */
    public static final ConversationTopBarDto m238953a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return (ConversationTopBarDto) f309426a.m53907m(str, new a().getType());
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    /* renamed from: b */
    public static final String m238954b(@NotNull ConversationTopBarDto conversationTopBarDto) {
        Intrinsics.checkNotNullParameter(conversationTopBarDto, "<this>");
        String strM53917x = f309426a.m53917x(conversationTopBarDto);
        Intrinsics.checkNotNullExpressionValue(strM53917x, "toJson(...)");
        return strM53917x;
    }
}

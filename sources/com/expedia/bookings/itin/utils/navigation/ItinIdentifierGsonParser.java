package com.expedia.bookings.itin.utils.navigation;

import com.google.gson.C19427e;
import com.google.gson.C19428f;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinIdentifierGsonParser.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifierGsonParser;", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifierGsonParserInterface;", "<init>", "()V", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "itinIdentifier", "", "toJson", "(Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;)Ljava/lang/String;", TypeaheadConstants.RESPONSE_FORMAT, "fromJson", "(Ljava/lang/String;)Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "Lcom/google/gson/e;", "kotlin.jvm.PlatformType", "gson", "Lcom/google/gson/e;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinIdentifierGsonParser implements ItinIdentifierGsonParserInterface {
    public static final int $stable = 8;
    private final C19427e gson = new C19428f().m53937e(ItinIdentifier.class, new ItinIdentifierDeserializer()).m53935c();

    @Override // com.expedia.bookings.itin.utils.navigation.ItinIdentifierGsonParserInterface
    @NotNull
    public ItinIdentifier fromJson(@NotNull String json) throws JsonSyntaxException {
        Intrinsics.checkNotNullParameter(json, "json");
        Object objM53906l = this.gson.m53906l(json, ItinIdentifier.class);
        Intrinsics.checkNotNullExpressionValue(objM53906l, "fromJson(...)");
        return (ItinIdentifier) objM53906l;
    }

    @Override // com.expedia.bookings.itin.utils.navigation.ItinIdentifierGsonParserInterface
    @NotNull
    public String toJson(@NotNull ItinIdentifier itinIdentifier) throws JsonIOException {
        Intrinsics.checkNotNullParameter(itinIdentifier, "itinIdentifier");
        String strM53918y = this.gson.m53918y(itinIdentifier, ItinIdentifier.class);
        Intrinsics.checkNotNullExpressionValue(strM53918y, "toJson(...)");
        return strM53918y;
    }
}

package p260g4;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PreferencesMapCompat.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m122960d2 = {"Lg4/d;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "datastore-preferences-proto"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: g4.d */
/* loaded from: classes.dex */
public final class C28860d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: PreferencesMapCompat.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lg4/d$a;", "", "<init>", "()V", "Ljava/io/InputStream;", "input", "Lg4/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/InputStream;)Lg4/f;", "datastore-preferences-proto"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: g4.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C28862f m85940a(@NotNull InputStream input) throws IOException {
            Intrinsics.checkNotNullParameter(input, "input");
            try {
                C28862f c28862fM85944J = C28862f.m85944J(input);
                Intrinsics.checkNotNullExpressionValue(c28862fM85944J, "{\n                PreferencesProto.PreferenceMap.parseFrom(input)\n            }");
                return c28862fM85944J;
            } catch (InvalidProtocolBufferException e14) {
                throw new CorruptionException("Unable to parse preferences proto.", e14);
            }
        }

        public Companion() {
        }
    }
}

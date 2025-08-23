package tw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.UStringsKt;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.AbstractC63331a;
import sw3.AbstractC70099b;
import uw3.AbstractC76757e;

/* compiled from: StreamingJsonDecoder.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Ltw3/r;", "Lqw3/a;", "Ltw3/a;", "lexer", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "<init>", "(Ltw3/a;Lsw3/b;)V", "Lpw3/f;", "descriptor", "", "E", "(Lpw3/f;)I", "y", "()I", "", "h", "()J", "", "H", "()B", "", "l", "()S", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltw3/a;", "Luw3/e;", "b", "Luw3/e;", "()Luw3/e;", "serializersModule", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tw3.r */
/* loaded from: classes11.dex */
public final class C74353r extends AbstractC63331a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final JsonReader lexer;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC76757e serializersModule;

    public C74353r(@NotNull JsonReader lexer, @NotNull AbstractC70099b json) {
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        Intrinsics.checkNotNullParameter(json, "json");
        this.lexer = lexer;
        this.serializersModule = json.getSerializersModule();
    }

    @Override // qw3.InterfaceC63333c
    /* renamed from: E */
    public int mo196988E(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        throw new IllegalStateException("unsupported");
    }

    @Override // qw3.AbstractC63331a, qw3.InterfaceC63335e
    /* renamed from: H */
    public byte mo196929H() {
        JsonReader jsonReader = this.lexer;
        String strM234146q = jsonReader.m234146q();
        try {
            return UStringsKt.m130368a(strM234146q);
        } catch (IllegalArgumentException unused) {
            JsonReader.m234113x(jsonReader, "Failed to parse type 'UByte' for input '" + strM234146q + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // qw3.InterfaceC63335e, qw3.InterfaceC63333c
    @NotNull
    /* renamed from: a, reason: from getter */
    public AbstractC76757e getSerializersModule() {
        return this.serializersModule;
    }

    @Override // qw3.AbstractC63331a, qw3.InterfaceC63335e
    /* renamed from: h */
    public long mo196937h() {
        JsonReader jsonReader = this.lexer;
        String strM234146q = jsonReader.m234146q();
        try {
            return UStringsKt.m130374g(strM234146q);
        } catch (IllegalArgumentException unused) {
            JsonReader.m234113x(jsonReader, "Failed to parse type 'ULong' for input '" + strM234146q + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // qw3.AbstractC63331a, qw3.InterfaceC63335e
    /* renamed from: l */
    public short mo196941l() {
        JsonReader jsonReader = this.lexer;
        String strM234146q = jsonReader.m234146q();
        try {
            return UStringsKt.m130377j(strM234146q);
        } catch (IllegalArgumentException unused) {
            JsonReader.m234113x(jsonReader, "Failed to parse type 'UShort' for input '" + strM234146q + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // qw3.AbstractC63331a, qw3.InterfaceC63335e
    /* renamed from: y */
    public int mo196953y() {
        JsonReader jsonReader = this.lexer;
        String strM234146q = jsonReader.m234146q();
        try {
            return UStringsKt.m130371d(strM234146q);
        } catch (IllegalArgumentException unused) {
            JsonReader.m234113x(jsonReader, "Failed to parse type 'UInt' for input '" + strM234146q + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }
}

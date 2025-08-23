package sw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import uw3.AbstractC76757e;

/* compiled from: Json.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u000f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0013\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\"\u0010\u0017\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\"\u0010\u0019\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\n\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\"\u0010\u001d\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u001b\u0010\f\"\u0004\b\u001c\u0010\u000eR(\u0010'\u001a\u00020\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001f\u0010 \u0012\u0004\b%\u0010&\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010*\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\n\u001a\u0004\b)\u0010\f\"\u0004\b\u0014\u0010\u000eR\"\u0010.\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010 \u001a\u0004\b,\u0010\"\"\u0004\b-\u0010$R(\u00107\u001a\u00020/8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b0\u00101\u0012\u0004\b6\u0010&\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010;\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010\n\u001a\u0004\b9\u0010\f\"\u0004\b:\u0010\u000eR(\u0010?\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b<\u0010\n\u0012\u0004\b>\u0010&\u001a\u0004\b=\u0010\f\"\u0004\b\u0018\u0010\u000eR(\u0010D\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b@\u0010\n\u0012\u0004\bC\u0010&\u001a\u0004\bA\u0010\f\"\u0004\bB\u0010\u000eR(\u0010I\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bE\u0010\n\u0012\u0004\bH\u0010&\u001a\u0004\bF\u0010\f\"\u0004\bG\u0010\u000eR\"\u0010M\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010\n\u001a\u0004\bK\u0010\f\"\u0004\bL\u0010\u000eR\"\u0010Q\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010\n\u001a\u0004\bO\u0010\f\"\u0004\bP\u0010\u000eR\"\u0010U\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010\n\u001a\u0004\bS\u0010\f\"\u0004\bT\u0010\u000eR\"\u0010[\u001a\u00020V8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\b\u0010\u0010Y\"\u0004\b\u001f\u0010Z¨\u0006\\"}, m122960d2 = {"Lsw3/e;", "", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "<init>", "(Lsw3/b;)V", "Lsw3/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsw3/g;", "", "Z", "getEncodeDefaults", "()Z", "setEncodeDefaults", "(Z)V", "encodeDefaults", "b", "getExplicitNulls", "setExplicitNulls", "explicitNulls", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getIgnoreUnknownKeys", "e", "ignoreUnknownKeys", "d", "isLenient", "setLenient", "getPrettyPrint", "setPrettyPrint", "prettyPrint", "", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "getPrettyPrintIndent", "()Ljava/lang/String;", "setPrettyPrintIndent", "(Ljava/lang/String;)V", "getPrettyPrintIndent$annotations", "()V", "prettyPrintIndent", "g", "getCoerceInputValues", "coerceInputValues", "h", "getClassDiscriminator", "setClassDiscriminator", "classDiscriminator", "Lsw3/a;", "i", "Lsw3/a;", "getClassDiscriminatorMode", "()Lsw3/a;", "setClassDiscriminatorMode", "(Lsw3/a;)V", "getClassDiscriminatorMode$annotations", "classDiscriminatorMode", "j", "getUseAlternativeNames", "setUseAlternativeNames", "useAlternativeNames", "k", "getDecodeEnumsCaseInsensitive", "getDecodeEnumsCaseInsensitive$annotations", "decodeEnumsCaseInsensitive", "l", "getAllowTrailingComma", "setAllowTrailingComma", "getAllowTrailingComma$annotations", "allowTrailingComma", "m", "getAllowComments", "setAllowComments", "getAllowComments$annotations", "allowComments", "n", "getAllowSpecialFloatingPointValues", "setAllowSpecialFloatingPointValues", "allowSpecialFloatingPointValues", "o", "getAllowStructuredMapKeys", "setAllowStructuredMapKeys", "allowStructuredMapKeys", "p", "getUseArrayPolymorphism", "setUseArrayPolymorphism", "useArrayPolymorphism", "Luw3/e;", "q", "Luw3/e;", "()Luw3/e;", "(Luw3/e;)V", "serializersModule", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sw3.e */
/* loaded from: classes11.dex */
public final class C70105e {

    /* renamed from: a, reason: from kotlin metadata */
    public boolean encodeDefaults;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean explicitNulls;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean ignoreUnknownKeys;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean isLenient;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean prettyPrint;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public String prettyPrintIndent;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean coerceInputValues;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public String classDiscriminator;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public EnumC70097a classDiscriminatorMode;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean useAlternativeNames;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean decodeEnumsCaseInsensitive;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean allowTrailingComma;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean allowComments;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean allowSpecialFloatingPointValues;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean allowStructuredMapKeys;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean useArrayPolymorphism;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public AbstractC76757e serializersModule;

    public C70105e(@NotNull AbstractC70099b json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.encodeDefaults = json.getConfiguration().getEncodeDefaults();
        this.explicitNulls = json.getConfiguration().getExplicitNulls();
        this.ignoreUnknownKeys = json.getConfiguration().getIgnoreUnknownKeys();
        this.isLenient = json.getConfiguration().getIsLenient();
        this.prettyPrint = json.getConfiguration().getPrettyPrint();
        this.prettyPrintIndent = json.getConfiguration().getPrettyPrintIndent();
        this.coerceInputValues = json.getConfiguration().getCoerceInputValues();
        this.classDiscriminator = json.getConfiguration().getClassDiscriminator();
        this.classDiscriminatorMode = json.getConfiguration().getClassDiscriminatorMode();
        this.useAlternativeNames = json.getConfiguration().getUseAlternativeNames();
        json.getConfiguration().m218784l();
        this.decodeEnumsCaseInsensitive = json.getConfiguration().getDecodeEnumsCaseInsensitive();
        this.allowTrailingComma = json.getConfiguration().getAllowTrailingComma();
        this.allowComments = json.getConfiguration().getAllowComments();
        this.allowSpecialFloatingPointValues = json.getConfiguration().getAllowSpecialFloatingPointValues();
        this.allowStructuredMapKeys = json.getConfiguration().getAllowStructuredMapKeys();
        this.useArrayPolymorphism = json.getConfiguration().getUseArrayPolymorphism();
        this.serializersModule = json.getSerializersModule();
    }

    @NotNull
    /* renamed from: a */
    public final JsonConfiguration m218763a() {
        if (this.useArrayPolymorphism) {
            if (!Intrinsics.m123810e(this.classDiscriminator, "type")) {
                throw new IllegalArgumentException("Class discriminator should not be specified when array polymorphism is specified");
            }
            if (this.classDiscriminatorMode != EnumC70097a.f280661f) {
                throw new IllegalArgumentException("useArrayPolymorphism option can only be used if classDiscriminatorMode in a default POLYMORPHIC state.");
            }
        }
        if (this.prettyPrint) {
            if (!Intrinsics.m123810e(this.prettyPrintIndent, "    ")) {
                String str = this.prettyPrintIndent;
                for (int i14 = 0; i14 < str.length(); i14++) {
                    char cCharAt = str.charAt(i14);
                    if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                        throw new IllegalArgumentException(("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had " + this.prettyPrintIndent).toString());
                    }
                }
            }
        } else if (!Intrinsics.m123810e(this.prettyPrintIndent, "    ")) {
            throw new IllegalArgumentException("Indent should not be specified when default printing mode is used");
        }
        return new JsonConfiguration(this.encodeDefaults, this.ignoreUnknownKeys, this.isLenient, this.allowStructuredMapKeys, this.prettyPrint, this.explicitNulls, this.prettyPrintIndent, this.coerceInputValues, this.useArrayPolymorphism, this.classDiscriminator, this.allowSpecialFloatingPointValues, this.useAlternativeNames, null, this.decodeEnumsCaseInsensitive, this.allowTrailingComma, this.allowComments, this.classDiscriminatorMode);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC76757e getSerializersModule() {
        return this.serializersModule;
    }

    /* renamed from: c */
    public final void m218765c(boolean z14) {
        this.coerceInputValues = z14;
    }

    /* renamed from: d */
    public final void m218766d(boolean z14) {
        this.decodeEnumsCaseInsensitive = z14;
    }

    /* renamed from: e */
    public final void m218767e(boolean z14) {
        this.ignoreUnknownKeys = z14;
    }

    /* renamed from: f */
    public final void m218768f(@NotNull AbstractC76757e abstractC76757e) {
        Intrinsics.checkNotNullParameter(abstractC76757e, "<set-?>");
        this.serializersModule = abstractC76757e;
    }
}

package ai3;

import ai3.EnumC1022a;
import au3.C5427b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.facebook.EnumC18603e0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import oi3.C57549a0;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AppEventsConversionsAPITransformer.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0004\u001e,*\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0007\u0010\bJC\u0010\r\u001a.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\nj\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u0001`\f2\u0006\u0010\t\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0014\u0010\u0015JW\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000bH\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u008b\u0001\u0010\u001e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000f2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000f2\u0018\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b0\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010!\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\u001b2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000bH\u0000¢\u0006\u0004\b!\u0010\"J3\u0010#\u001a\u00020\u00132\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b#\u0010$J3\u0010%\u001a\u00020\u00132\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b%\u0010$J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010(JA\u0010*\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\u001b2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b*\u0010+JQ\u0010,\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\u001b2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b2\u0018\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b0\u001bH\u0002¢\u0006\u0004\b,\u0010-J\u008f\u0001\u0010.\u001a\u00020\u00192\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000f2.\u0010\u001c\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b0\nj\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b`\f2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000fH\u0002¢\u0006\u0004\b.\u0010/R \u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u0002000\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00101R \u00105\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u0002040\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b*\u00101R \u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002060\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u00101¨\u00068"}, m122960d2 = {"Lai3/e;", "", "<init>", "()V", "", "field", "value", "l", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "appEvents", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "k", "(Ljava/lang/String;)Ljava/util/ArrayList;", "", "userData", "appData", "Lai3/b;", "", "g", "(Ljava/util/Map;Ljava/util/Map;Lai3/b;Ljava/lang/Object;)V", "restOfData", "d", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;", "Lai3/a;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", "customEvents", "eventTime", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lai3/a;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/lang/Object;)Ljava/util/List;", "parameters", "e", "(Ljava/util/Map;)Ljava/util/List;", "h", "(Ljava/util/Map;Lai3/b;Ljava/lang/Object;)V", "i", "input", "j", "(Ljava/lang/String;)Ljava/lang/String;", "commonFields", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/Map;Ljava/lang/Object;)Ljava/util/List;", "b", "(Ljava/util/Map;Ljava/util/List;)Ljava/util/List;", PhoneLaunchActivity.TAG, "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/ArrayList;Ljava/util/Map;)Lai3/a;", "Lai3/e$c;", "Ljava/util/Map;", "topLevelTransformations", "Lai3/m;", "Lai3/e$b;", "customEventTransformations", "Lai3/j;", "standardEventTransformations", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ai3.e */
/* loaded from: classes7.dex */
public final class C1026e {

    /* renamed from: a */
    @NotNull
    public static final C1026e f5430a = new C1026e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Map<EnumC1023b, SectionFieldMapping> topLevelTransformations;

    /* renamed from: c, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final Map<EnumC1034m, SectionCustomEventFieldMapping> customEventTransformations;

    /* renamed from: d, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final Map<String, EnumC1031j> standardEventTransformations;

    /* compiled from: AppEventsConversionsAPITransformer.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lai3/e$a;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ai3.e$a */
    public enum a {
        OPTIONS("data_processing_options"),
        COUNTRY("data_processing_options_country"),
        STATE("data_processing_options_state");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String rawValue;

        /* compiled from: AppEventsConversionsAPITransformer.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lai3/e$a$a;", "", "<init>", "()V", "", "rawValue", "Lai3/e$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lai3/e$a;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
        /* renamed from: ai3.e$a$a, reason: collision with other inner class name and from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final a m3358a(@NotNull String rawValue) {
                Intrinsics.checkNotNullParameter(rawValue, "rawValue");
                for (a aVar : a.valuesCustom()) {
                    if (Intrinsics.m123810e(aVar.getRawValue(), rawValue)) {
                        return aVar;
                    }
                }
                return null;
            }

            public Companion() {
            }
        }

        a(String str) {
            this.rawValue = str;
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static a[] valuesCustom() {
            a[] aVarArrValuesCustom = values();
            return (a[]) Arrays.copyOf(aVarArrValuesCustom, aVarArrValuesCustom.length);
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getRawValue() {
            return this.rawValue;
        }
    }

    /* compiled from: AppEventsConversionsAPITransformer.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u0012\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lai3/e$b;", "", "Lai3/k;", "section", "Lai3/i;", "field", "<init>", "(Lai3/k;Lai3/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lai3/k;", "b", "()Lai3/k;", "setSection", "(Lai3/k;)V", "Lai3/i;", "()Lai3/i;", "setField", "(Lai3/i;)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ai3.e$b, reason: from toString */
    public static final /* data */ class SectionCustomEventFieldMapping {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public EnumC1032k section;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public EnumC1030i field;

        public SectionCustomEventFieldMapping(EnumC1032k enumC1032k, @NotNull EnumC1030i field) {
            Intrinsics.checkNotNullParameter(field, "field");
            this.section = enumC1032k;
            this.field = field;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EnumC1030i getField() {
            return this.field;
        }

        /* renamed from: b, reason: from getter */
        public final EnumC1032k getSection() {
            return this.section;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SectionCustomEventFieldMapping)) {
                return false;
            }
            SectionCustomEventFieldMapping sectionCustomEventFieldMapping = (SectionCustomEventFieldMapping) other;
            return this.section == sectionCustomEventFieldMapping.section && this.field == sectionCustomEventFieldMapping.field;
        }

        public int hashCode() {
            EnumC1032k enumC1032k = this.section;
            return ((enumC1032k == null ? 0 : enumC1032k.hashCode()) * 31) + this.field.hashCode();
        }

        @NotNull
        public String toString() {
            return "SectionCustomEventFieldMapping(section=" + this.section + ", field=" + this.field + ')';
        }
    }

    /* compiled from: AppEventsConversionsAPITransformer.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u0012\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lai3/e$c;", "", "Lai3/k;", "section", "Lai3/l;", "field", "<init>", "(Lai3/k;Lai3/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lai3/k;", "b", "()Lai3/k;", "setSection", "(Lai3/k;)V", "Lai3/l;", "()Lai3/l;", "setField", "(Lai3/l;)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ai3.e$c, reason: from toString */
    public static final /* data */ class SectionFieldMapping {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public EnumC1032k section;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public EnumC1033l field;

        public SectionFieldMapping(@NotNull EnumC1032k section, EnumC1033l enumC1033l) {
            Intrinsics.checkNotNullParameter(section, "section");
            this.section = section;
            this.field = enumC1033l;
        }

        /* renamed from: a, reason: from getter */
        public final EnumC1033l getField() {
            return this.field;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EnumC1032k getSection() {
            return this.section;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SectionFieldMapping)) {
                return false;
            }
            SectionFieldMapping sectionFieldMapping = (SectionFieldMapping) other;
            return this.section == sectionFieldMapping.section && this.field == sectionFieldMapping.field;
        }

        public int hashCode() {
            int iHashCode = this.section.hashCode() * 31;
            EnumC1033l enumC1033l = this.field;
            return iHashCode + (enumC1033l == null ? 0 : enumC1033l.hashCode());
        }

        @NotNull
        public String toString() {
            return "SectionFieldMapping(section=" + this.section + ", field=" + this.field + ')';
        }
    }

    /* compiled from: AppEventsConversionsAPITransformer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lai3/e$d;", "", "<init>", "(Ljava/lang/String;I)V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PhoneLaunchActivity.TAG, "g", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ai3.e$d */
    public enum d {
        ARRAY,
        BOOL,
        INT;


        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* compiled from: AppEventsConversionsAPITransformer.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lai3/e$d$a;", "", "<init>", "()V", "", "rawValue", "Lai3/e$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lai3/e$d;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
        /* renamed from: ai3.e$d$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final d m3364a(@NotNull String rawValue) {
                Intrinsics.checkNotNullParameter(rawValue, "rawValue");
                if (Intrinsics.m123810e(rawValue, EnumC1023b.EXT_INFO.getRawValue())) {
                    return d.ARRAY;
                }
                if (Intrinsics.m123810e(rawValue, EnumC1023b.URL_SCHEMES.getRawValue())) {
                    return d.ARRAY;
                }
                if (Intrinsics.m123810e(rawValue, EnumC1034m.CONTENT_IDS.getRawValue())) {
                    return d.ARRAY;
                }
                if (Intrinsics.m123810e(rawValue, EnumC1034m.CONTENTS.getRawValue())) {
                    return d.ARRAY;
                }
                if (Intrinsics.m123810e(rawValue, a.OPTIONS.getRawValue())) {
                    return d.ARRAY;
                }
                if (Intrinsics.m123810e(rawValue, EnumC1023b.ADV_TE.getRawValue())) {
                    return d.BOOL;
                }
                if (Intrinsics.m123810e(rawValue, EnumC1023b.APP_TE.getRawValue())) {
                    return d.BOOL;
                }
                if (Intrinsics.m123810e(rawValue, EnumC1034m.EVENT_TIME.getRawValue())) {
                    return d.INT;
                }
                return null;
            }

            public Companion() {
            }
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static d[] valuesCustom() {
            d[] dVarArrValuesCustom = values();
            return (d[]) Arrays.copyOf(dVarArrValuesCustom, dVarArrValuesCustom.length);
        }
    }

    /* compiled from: AppEventsConversionsAPITransformer.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ai3.e$e */
    public /* synthetic */ class e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5449a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f5450b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f5451c;

        static {
            int[] iArr = new int[d.valuesCustom().length];
            iArr[d.ARRAY.ordinal()] = 1;
            iArr[d.BOOL.ordinal()] = 2;
            iArr[d.INT.ordinal()] = 3;
            f5449a = iArr;
            int[] iArr2 = new int[EnumC1032k.valuesCustom().length];
            iArr2[EnumC1032k.APP_DATA.ordinal()] = 1;
            iArr2[EnumC1032k.USER_DATA.ordinal()] = 2;
            f5450b = iArr2;
            int[] iArr3 = new int[EnumC1022a.valuesCustom().length];
            iArr3[EnumC1022a.MOBILE_APP_INSTALL.ordinal()] = 1;
            iArr3[EnumC1022a.CUSTOM.ordinal()] = 2;
            f5451c = iArr3;
        }
    }

    static {
        EnumC1023b enumC1023b = EnumC1023b.ANON_ID;
        EnumC1032k enumC1032k = EnumC1032k.USER_DATA;
        Pair pairM122991a = TuplesKt.m122991a(enumC1023b, new SectionFieldMapping(enumC1032k, EnumC1033l.ANON_ID));
        Pair pairM122991a2 = TuplesKt.m122991a(EnumC1023b.APP_USER_ID, new SectionFieldMapping(enumC1032k, EnumC1033l.FB_LOGIN_ID));
        Pair pairM122991a3 = TuplesKt.m122991a(EnumC1023b.ADVERTISER_ID, new SectionFieldMapping(enumC1032k, EnumC1033l.MAD_ID));
        Pair pairM122991a4 = TuplesKt.m122991a(EnumC1023b.PAGE_ID, new SectionFieldMapping(enumC1032k, EnumC1033l.PAGE_ID));
        Pair pairM122991a5 = TuplesKt.m122991a(EnumC1023b.PAGE_SCOPED_USER_ID, new SectionFieldMapping(enumC1032k, EnumC1033l.PAGE_SCOPED_USER_ID));
        EnumC1023b enumC1023b2 = EnumC1023b.ADV_TE;
        EnumC1032k enumC1032k2 = EnumC1032k.APP_DATA;
        topLevelTransformations = C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, pairM122991a5, TuplesKt.m122991a(enumC1023b2, new SectionFieldMapping(enumC1032k2, EnumC1033l.ADV_TE)), TuplesKt.m122991a(EnumC1023b.APP_TE, new SectionFieldMapping(enumC1032k2, EnumC1033l.APP_TE)), TuplesKt.m122991a(EnumC1023b.CONSIDER_VIEWS, new SectionFieldMapping(enumC1032k2, EnumC1033l.CONSIDER_VIEWS)), TuplesKt.m122991a(EnumC1023b.DEVICE_TOKEN, new SectionFieldMapping(enumC1032k2, EnumC1033l.DEVICE_TOKEN)), TuplesKt.m122991a(EnumC1023b.EXT_INFO, new SectionFieldMapping(enumC1032k2, EnumC1033l.EXT_INFO)), TuplesKt.m122991a(EnumC1023b.INCLUDE_DWELL_DATA, new SectionFieldMapping(enumC1032k2, EnumC1033l.INCLUDE_DWELL_DATA)), TuplesKt.m122991a(EnumC1023b.INCLUDE_VIDEO_DATA, new SectionFieldMapping(enumC1032k2, EnumC1033l.INCLUDE_VIDEO_DATA)), TuplesKt.m122991a(EnumC1023b.INSTALL_REFERRER, new SectionFieldMapping(enumC1032k2, EnumC1033l.INSTALL_REFERRER)), TuplesKt.m122991a(EnumC1023b.INSTALLER_PACKAGE, new SectionFieldMapping(enumC1032k2, EnumC1033l.INSTALLER_PACKAGE)), TuplesKt.m122991a(EnumC1023b.RECEIPT_DATA, new SectionFieldMapping(enumC1032k2, EnumC1033l.RECEIPT_DATA)), TuplesKt.m122991a(EnumC1023b.URL_SCHEMES, new SectionFieldMapping(enumC1032k2, EnumC1033l.URL_SCHEMES)), TuplesKt.m122991a(EnumC1023b.USER_DATA, new SectionFieldMapping(enumC1032k, null)));
        Pair pairM122991a6 = TuplesKt.m122991a(EnumC1034m.EVENT_TIME, new SectionCustomEventFieldMapping(null, EnumC1030i.EVENT_TIME));
        Pair pairM122991a7 = TuplesKt.m122991a(EnumC1034m.EVENT_NAME, new SectionCustomEventFieldMapping(null, EnumC1030i.EVENT_NAME));
        EnumC1034m enumC1034m = EnumC1034m.VALUE_TO_SUM;
        EnumC1032k enumC1032k3 = EnumC1032k.CUSTOM_DATA;
        customEventTransformations = C41077t.m123594n(pairM122991a6, pairM122991a7, TuplesKt.m122991a(enumC1034m, new SectionCustomEventFieldMapping(enumC1032k3, EnumC1030i.VALUE_TO_SUM)), TuplesKt.m122991a(EnumC1034m.CONTENT_IDS, new SectionCustomEventFieldMapping(enumC1032k3, EnumC1030i.CONTENT_IDS)), TuplesKt.m122991a(EnumC1034m.CONTENTS, new SectionCustomEventFieldMapping(enumC1032k3, EnumC1030i.CONTENTS)), TuplesKt.m122991a(EnumC1034m.CONTENT_TYPE, new SectionCustomEventFieldMapping(enumC1032k3, EnumC1030i.CONTENT_TYPE)), TuplesKt.m122991a(EnumC1034m.CURRENCY, new SectionCustomEventFieldMapping(enumC1032k3, EnumC1030i.CURRENCY)), TuplesKt.m122991a(EnumC1034m.DESCRIPTION, new SectionCustomEventFieldMapping(enumC1032k3, EnumC1030i.DESCRIPTION)), TuplesKt.m122991a(EnumC1034m.LEVEL, new SectionCustomEventFieldMapping(enumC1032k3, EnumC1030i.LEVEL)), TuplesKt.m122991a(EnumC1034m.MAX_RATING_VALUE, new SectionCustomEventFieldMapping(enumC1032k3, EnumC1030i.MAX_RATING_VALUE)), TuplesKt.m122991a(EnumC1034m.NUM_ITEMS, new SectionCustomEventFieldMapping(enumC1032k3, EnumC1030i.NUM_ITEMS)), TuplesKt.m122991a(EnumC1034m.PAYMENT_INFO_AVAILABLE, new SectionCustomEventFieldMapping(enumC1032k3, EnumC1030i.PAYMENT_INFO_AVAILABLE)), TuplesKt.m122991a(EnumC1034m.REGISTRATION_METHOD, new SectionCustomEventFieldMapping(enumC1032k3, EnumC1030i.REGISTRATION_METHOD)), TuplesKt.m122991a(EnumC1034m.SEARCH_STRING, new SectionCustomEventFieldMapping(enumC1032k3, EnumC1030i.SEARCH_STRING)), TuplesKt.m122991a(EnumC1034m.SUCCESS, new SectionCustomEventFieldMapping(enumC1032k3, EnumC1030i.SUCCESS)), TuplesKt.m122991a(EnumC1034m.ORDER_ID, new SectionCustomEventFieldMapping(enumC1032k3, EnumC1030i.ORDER_ID)), TuplesKt.m122991a(EnumC1034m.AD_TYPE, new SectionCustomEventFieldMapping(enumC1032k3, EnumC1030i.AD_TYPE)));
        standardEventTransformations = C41077t.m123594n(TuplesKt.m122991a("fb_mobile_achievement_unlocked", EnumC1031j.UNLOCKED_ACHIEVEMENT), TuplesKt.m122991a("fb_mobile_activate_app", EnumC1031j.ACTIVATED_APP), TuplesKt.m122991a("fb_mobile_add_payment_info", EnumC1031j.ADDED_PAYMENT_INFO), TuplesKt.m122991a("fb_mobile_add_to_cart", EnumC1031j.ADDED_TO_CART), TuplesKt.m122991a("fb_mobile_add_to_wishlist", EnumC1031j.ADDED_TO_WISHLIST), TuplesKt.m122991a("fb_mobile_complete_registration", EnumC1031j.COMPLETED_REGISTRATION), TuplesKt.m122991a("fb_mobile_content_view", EnumC1031j.VIEWED_CONTENT), TuplesKt.m122991a("fb_mobile_initiated_checkout", EnumC1031j.INITIATED_CHECKOUT), TuplesKt.m122991a("fb_mobile_level_achieved", EnumC1031j.ACHIEVED_LEVEL), TuplesKt.m122991a("fb_mobile_purchase", EnumC1031j.PURCHASED), TuplesKt.m122991a("fb_mobile_rate", EnumC1031j.RATED), TuplesKt.m122991a("fb_mobile_search", EnumC1031j.SEARCHED), TuplesKt.m122991a("fb_mobile_spent_credits", EnumC1031j.SPENT_CREDITS), TuplesKt.m122991a("fb_mobile_tutorial_completion", EnumC1031j.COMPLETED_TUTORIAL));
    }

    @JvmStatic
    /* renamed from: k */
    public static final ArrayList<Map<String, Object>> m3344k(@NotNull String appEvents) {
        Intrinsics.checkNotNullParameter(appEvents, "appEvents");
        ArrayList<Map> arrayList = new ArrayList();
        try {
            C57569k0 c57569k0 = C57569k0.f228819a;
            for (String str : C57569k0.m179941m(new JSONArray(appEvents))) {
                C57569k0 c57569k02 = C57569k0.f228819a;
                arrayList.add(C57569k0.m179943n(new JSONObject(str)));
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            ArrayList<Map<String, Object>> arrayList2 = new ArrayList<>();
            for (Map map : arrayList) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (String str2 : map.keySet()) {
                    EnumC1034m enumC1034mM3394a = EnumC1034m.INSTANCE.m3394a(str2);
                    SectionCustomEventFieldMapping sectionCustomEventFieldMapping = customEventTransformations.get(enumC1034mM3394a);
                    if (enumC1034mM3394a != null && sectionCustomEventFieldMapping != null) {
                        EnumC1032k section = sectionCustomEventFieldMapping.getSection();
                        if (section == null) {
                            try {
                                String rawValue = sectionCustomEventFieldMapping.getField().getRawValue();
                                if (enumC1034mM3394a == EnumC1034m.EVENT_NAME && ((String) map.get(str2)) != null) {
                                    C1026e c1026e = f5430a;
                                    Object obj = map.get(str2);
                                    if (obj == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                    }
                                    linkedHashMap2.put(rawValue, c1026e.m3355j((String) obj));
                                } else if (enumC1034mM3394a == EnumC1034m.EVENT_TIME && ((Integer) map.get(str2)) != null) {
                                    Object obj2 = map.get(str2);
                                    if (obj2 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
                                    }
                                    Object objM3345l = m3345l(str2, obj2);
                                    if (objM3345l == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
                                    }
                                    linkedHashMap2.put(rawValue, objM3345l);
                                }
                            } catch (ClassCastException e14) {
                                C57549a0.INSTANCE.m179791c(EnumC18603e0.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents ClassCastException: \n %s ", C5427b.m25158c(e14));
                            }
                        } else if (section == EnumC1032k.CUSTOM_DATA) {
                            String rawValue2 = sectionCustomEventFieldMapping.getField().getRawValue();
                            Object obj3 = map.get(str2);
                            if (obj3 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
                            }
                            Object objM3345l2 = m3345l(str2, obj3);
                            if (objM3345l2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
                            }
                            linkedHashMap.put(rawValue2, objM3345l2);
                        } else {
                            continue;
                        }
                    }
                }
                if (!linkedHashMap.isEmpty()) {
                    linkedHashMap2.put(EnumC1032k.CUSTOM_DATA.getRawValue(), linkedHashMap);
                }
                arrayList2.add(linkedHashMap2);
            }
            return arrayList2;
        } catch (JSONException e15) {
            C57549a0.INSTANCE.m179791c(EnumC18603e0.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", appEvents, e15);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.Map] */
    @JvmStatic
    /* renamed from: l */
    public static final Object m3345l(@NotNull String field, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(value, "value");
        d dVarM3364a = d.INSTANCE.m3364a(field);
        String str = value instanceof String ? (String) value : null;
        if (dVarM3364a == null || str == null) {
            return value;
        }
        int i14 = e.f5449a[dVarM3364a.ordinal()];
        if (i14 != 1) {
            if (i14 != 2) {
                if (i14 == 3) {
                    return StringsKt.toIntOrNull(value.toString());
                }
                throw new NoWhenBranchMatchedException();
            }
            Integer intOrNull = StringsKt.toIntOrNull(str.toString());
            if (intOrNull != null) {
                return Boolean.valueOf(intOrNull.intValue() != 0);
            }
            return null;
        }
        try {
            C57569k0 c57569k0 = C57569k0.f228819a;
            List<String> listM179941m = C57569k0.m179941m(new JSONArray(str));
            ArrayList arrayList = new ArrayList();
            Iterator it = listM179941m.iterator();
            while (it.hasNext()) {
                ?? M179941m = (String) it.next();
                try {
                    try {
                        C57569k0 c57569k02 = C57569k0.f228819a;
                        M179941m = C57569k0.m179943n(new JSONObject((String) M179941m));
                    } catch (JSONException unused) {
                    }
                } catch (JSONException unused2) {
                    C57569k0 c57569k03 = C57569k0.f228819a;
                    M179941m = C57569k0.m179941m(new JSONArray((String) M179941m));
                }
                arrayList.add(M179941m);
            }
            return arrayList;
        } catch (JSONException e14) {
            C57549a0.INSTANCE.m179791c(EnumC18603e0.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", value, e14);
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public final List<Map<String, Object>> m3346a(@NotNull EnumC1022a eventType, @NotNull Map<String, Object> userData, @NotNull Map<String, Object> appData, @NotNull Map<String, Object> restOfData, @NotNull List<? extends Map<String, ? extends Object>> customEvents, Object eventTime) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(userData, "userData");
        Intrinsics.checkNotNullParameter(appData, "appData");
        Intrinsics.checkNotNullParameter(restOfData, "restOfData");
        Intrinsics.checkNotNullParameter(customEvents, "customEvents");
        Map<String, Object> mapM3349d = m3349d(userData, appData, restOfData);
        int i14 = e.f5451c[eventType.ordinal()];
        if (i14 == 1) {
            return m3348c(mapM3349d, eventTime);
        }
        if (i14 != 2) {
            return null;
        }
        return m3347b(mapM3349d, customEvents);
    }

    /* renamed from: b */
    public final List<Map<String, Object>> m3347b(Map<String, ? extends Object> commonFields, List<? extends Map<String, ? extends Object>> customEvents) {
        if (customEvents.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = customEvents.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(commonFields);
            linkedHashMap.putAll(map);
            arrayList.add(linkedHashMap);
        }
        return arrayList;
    }

    /* renamed from: c */
    public final List<Map<String, Object>> m3348c(Map<String, ? extends Object> commonFields, Object eventTime) {
        if (eventTime == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(commonFields);
        linkedHashMap.put(EnumC1030i.EVENT_NAME.getRawValue(), EnumC1035n.MOBILE_APP_INSTALL.getRawValue());
        linkedHashMap.put(EnumC1030i.EVENT_TIME.getRawValue(), eventTime);
        return C41062e.m123518e(linkedHashMap);
    }

    @NotNull
    /* renamed from: d */
    public final Map<String, Object> m3349d(@NotNull Map<String, ? extends Object> userData, @NotNull Map<String, ? extends Object> appData, @NotNull Map<String, ? extends Object> restOfData) {
        Intrinsics.checkNotNullParameter(userData, "userData");
        Intrinsics.checkNotNullParameter(appData, "appData");
        Intrinsics.checkNotNullParameter(restOfData, "restOfData");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(EnumC1035n.ACTION_SOURCE.getRawValue(), EnumC1035n.APP.getRawValue());
        linkedHashMap.put(EnumC1032k.USER_DATA.getRawValue(), userData);
        linkedHashMap.put(EnumC1032k.APP_DATA.getRawValue(), appData);
        linkedHashMap.putAll(restOfData);
        return linkedHashMap;
    }

    /* renamed from: e */
    public final List<Map<String, Object>> m3350e(@NotNull Map<String, ? extends Object> parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList<Map<String, Object>> arrayList = new ArrayList<>();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        EnumC1022a enumC1022aM3351f = m3351f(parameters, linkedHashMap, linkedHashMap2, arrayList, linkedHashMap3);
        if (enumC1022aM3351f == EnumC1022a.OTHER) {
            return null;
        }
        return m3346a(enumC1022aM3351f, linkedHashMap, linkedHashMap2, linkedHashMap3, arrayList, parameters.get(EnumC1035n.INSTALL_EVENT_TIME.getRawValue()));
    }

    /* renamed from: f */
    public final EnumC1022a m3351f(Map<String, ? extends Object> parameters, Map<String, Object> userData, Map<String, Object> appData, ArrayList<Map<String, Object>> customEvents, Map<String, Object> restOfData) {
        Object obj = parameters.get(EnumC1035n.EVENT.getRawValue());
        EnumC1022a.Companion companion = EnumC1022a.INSTANCE;
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        EnumC1022a enumC1022aM3332a = companion.m3332a((String) obj);
        if (enumC1022aM3332a != EnumC1022a.OTHER) {
            for (Map.Entry<String, ? extends Object> entry : parameters.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                EnumC1023b enumC1023bM3335a = EnumC1023b.INSTANCE.m3335a(key);
                if (enumC1023bM3335a != null) {
                    f5430a.m3352g(userData, appData, enumC1023bM3335a, value);
                } else {
                    boolean zM123810e = Intrinsics.m123810e(key, EnumC1032k.CUSTOM_EVENTS.getRawValue());
                    boolean z14 = value instanceof String;
                    if (enumC1022aM3332a == EnumC1022a.CUSTOM && zM123810e && z14) {
                        ArrayList<Map<String, Object>> arrayListM3344k = m3344k((String) value);
                        if (arrayListM3344k != null) {
                            customEvents.addAll(arrayListM3344k);
                        }
                    } else if (a.INSTANCE.m3358a(key) != null) {
                        restOfData.put(key, value);
                    }
                }
            }
        }
        return enumC1022aM3332a;
    }

    /* renamed from: g */
    public final void m3352g(@NotNull Map<String, Object> userData, @NotNull Map<String, Object> appData, @NotNull EnumC1023b field, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(userData, "userData");
        Intrinsics.checkNotNullParameter(appData, "appData");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(value, "value");
        SectionFieldMapping sectionFieldMapping = topLevelTransformations.get(field);
        if (sectionFieldMapping == null) {
            return;
        }
        int i14 = e.f5450b[sectionFieldMapping.getSection().ordinal()];
        if (i14 == 1) {
            m3353h(appData, field, value);
        } else {
            if (i14 != 2) {
                return;
            }
            m3354i(userData, field, value);
        }
    }

    /* renamed from: h */
    public final void m3353h(Map<String, Object> appData, EnumC1023b field, Object value) {
        SectionFieldMapping sectionFieldMapping = topLevelTransformations.get(field);
        EnumC1033l field2 = sectionFieldMapping == null ? null : sectionFieldMapping.getField();
        if (field2 == null) {
            return;
        }
        appData.put(field2.getRawValue(), value);
    }

    /* renamed from: i */
    public final void m3354i(Map<String, Object> userData, EnumC1023b field, Object value) {
        if (field == EnumC1023b.USER_DATA) {
            try {
                C57569k0 c57569k0 = C57569k0.f228819a;
                userData.putAll(C57569k0.m179943n(new JSONObject((String) value)));
                return;
            } catch (JSONException e14) {
                C57549a0.INSTANCE.m179791c(EnumC18603e0.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", value, e14);
                return;
            }
        }
        SectionFieldMapping sectionFieldMapping = topLevelTransformations.get(field);
        EnumC1033l field2 = sectionFieldMapping == null ? null : sectionFieldMapping.getField();
        if (field2 == null) {
            return;
        }
        userData.put(field2.getRawValue(), value);
    }

    /* renamed from: j */
    public final String m3355j(String input) {
        Map<String, EnumC1031j> map = standardEventTransformations;
        if (!map.containsKey(input)) {
            return input;
        }
        EnumC1031j enumC1031j = map.get(input);
        return enumC1031j == null ? "" : enumC1031j.getRawValue();
    }
}

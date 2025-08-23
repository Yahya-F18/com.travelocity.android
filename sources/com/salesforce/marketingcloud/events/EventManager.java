package com.salesforce.marketingcloud.events;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MCKeep;
import com.salesforce.marketingcloud.sfmcsdk.components.events.Event;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@MCKeep
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \n2\u00020\u0001:\u0002\t\nB\u0007\b\u0000¢\u0006\u0002\u0010\u0002J%\u0010\u0003\u001a\u00020\u00042\u0016\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H'¢\u0006\u0002\u0010\b¨\u0006\u000b"}, m122960d2 = {"Lcom/salesforce/marketingcloud/events/EventManager;", "", "()V", "track", "", Key.EVENTS, "", "Lcom/salesforce/marketingcloud/events/Event;", "([Lcom/salesforce/marketingcloud/events/Event;)V", "AuthEventType", "Companion", "sdk_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public abstract class EventManager {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String TAG = C20144g.m57918a("EventManager");

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @MCKeep
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/salesforce/marketingcloud/events/EventManager$AuthEventType;", "", "(Ljava/lang/String;I)V", "LOGIN", "sdk_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class AuthEventType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AuthEventType[] $VALUES;
        public static final AuthEventType LOGIN = new AuthEventType("LOGIN", 0);

        private static final /* synthetic */ AuthEventType[] $values() {
            return new AuthEventType[]{LOGIN};
        }

        static {
            AuthEventType[] authEventTypeArr$values = $values();
            $VALUES = authEventTypeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(authEventTypeArr$values);
        }

        private AuthEventType(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<AuthEventType> getEntries() {
            return $ENTRIES;
        }

        public static AuthEventType valueOf(String str) {
            return (AuthEventType) Enum.valueOf(AuthEventType.class, str);
        }

        public static AuthEventType[] values() {
            return (AuthEventType[]) $VALUES.clone();
        }
    }

    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J2\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007J&\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0004H\u0007J\u0012\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, m122960d2 = {"Lcom/salesforce/marketingcloud/events/EventManager$Companion;", "", "", "name", "", C20314k.a.f69536h, "Lcom/salesforce/marketingcloud/sfmcsdk/components/events/Event$Producer;", "producer", "Lcom/salesforce/marketingcloud/events/Event;", "customEvent", "input", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "b", "TAG", "Ljava/lang/String;", "<init>", "()V", "sdk_release"}, m122961k = 1, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    public static final class Companion {

        /* renamed from: com.salesforce.marketingcloud.events.EventManager$Companion$a */
        public static final class C20121a extends Lambda implements Function0<String> {

            /* renamed from: a */
            final /* synthetic */ String f68576a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C20121a(String str) {
                super(0);
                this.f68576a = str;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return this.f68576a + " contains a \".\" and will be dropped.";
            }
        }

        /* renamed from: com.salesforce.marketingcloud.events.EventManager$Companion$b */
        public static final class C20122b extends Lambda implements Function0<String> {

            /* renamed from: a */
            final /* synthetic */ String f68577a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C20122b(String str) {
                super(0);
                this.f68577a = str;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return this.f68577a + " is null, blank, starts with a \"$\", or contains a line break and will be dropped.";
            }
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public static /* synthetic */ Event m57829a(Companion companion, String str, Map map, Event.Producer producer, int i14, Object obj) {
            if ((i14 & 2) != 0) {
                map = C41077t.m123590j();
            }
            if ((i14 & 4) != 0) {
                producer = Event.Producer.PUSH;
            }
            return companion.customEvent(str, map, producer);
        }

        /* renamed from: b */
        public final String m57831b(@NotNull String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            String string = StringsKt.m130352t1(input).toString();
            if (!StringsKt.m130339n0(string) && !C41405k.m130413P(string, "$", false, 2, null) && !StringsKt.m130301U(string, "\n", false, 2, null) && !StringsKt.m130301U(string, "\r", false, 2, null)) {
                return string;
            }
            C20144g.m57936e(C20144g.f68663a, EventManager.TAG, null, new C20122b(input), 2, null);
            return null;
        }

        @MCKeep
        @JvmStatic
        public final Event customEvent(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return customEvent(name, C41077t.m123590j(), Event.Producer.PUSH);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final String m57830a(@NotNull String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            if (!StringsKt.m130301U(input, TypeaheadConstants.DOT_VALUE, false, 2, null)) {
                return m57831b(input);
            }
            C20144g.m57936e(C20144g.f68663a, EventManager.TAG, null, new C20121a(input), 2, null);
            return null;
        }

        @MCKeep
        @JvmStatic
        public final Event customEvent(@NotNull String name, @NotNull Map<String, ? extends Object> attributes) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            return customEvent(name, attributes, Event.Producer.PUSH);
        }

        @MCKeep
        @JvmStatic
        public final Event customEvent(@NotNull String name, @NotNull Map<String, ? extends Object> attributes, @NotNull Event.Producer producer) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            Intrinsics.checkNotNullParameter(producer, "producer");
            String strM57831b = m57831b(name);
            if (strM57831b == null) {
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ? extends Object> entry : attributes.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                String strM57830a = EventManager.INSTANCE.m57830a(key);
                if (strM57830a != null) {
                    linkedHashMap.put(strM57830a, value);
                }
            }
            return new C20124b(strM57831b, linkedHashMap, producer);
        }
    }

    @MCKeep
    @JvmStatic
    public static final Event customEvent(@NotNull String str) {
        return INSTANCE.customEvent(str);
    }

    @Deprecated
    public abstract void track(@NotNull Event... events);

    @MCKeep
    @JvmStatic
    public static final Event customEvent(@NotNull String str, @NotNull Map<String, ? extends Object> map) {
        return INSTANCE.customEvent(str, map);
    }

    @MCKeep
    @JvmStatic
    public static final Event customEvent(@NotNull String str, @NotNull Map<String, ? extends Object> map, @NotNull Event.Producer producer) {
        return INSTANCE.customEvent(str, map, producer);
    }
}

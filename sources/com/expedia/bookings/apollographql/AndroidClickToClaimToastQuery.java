package com.expedia.bookings.apollographql;

import com.expedia.bookings.apollographql.adapter.AndroidClickToClaimToastQuery_ResponseAdapter;
import com.expedia.bookings.apollographql.adapter.AndroidClickToClaimToastQuery_VariablesAdapter;
import com.expedia.bookings.apollographql.selections.AndroidClickToClaimToastQuerySelections;
import com.expedia.bookings.apollographql.type.ContextInput;
import com.expedia.bookings.apollographql.type.Query;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: AndroidClickToClaimToastQuery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004./0-B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\nJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\nJ$\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b!\u0010\nJ\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00112\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b*\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\n¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/AndroidClickToClaimToastQuery;", "Lma/y0;", "Lcom/expedia/bookings/apollographql/AndroidClickToClaimToastQuery$Data;", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "context", "", "offerCode", "<init>", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "component1", "()Lcom/expedia/bookings/apollographql/type/ContextInput;", "component2", "copy", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Ljava/lang/String;)Lcom/expedia/bookings/apollographql/AndroidClickToClaimToastQuery;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "getContext", "Ljava/lang/String;", "getOfferCode", "Companion", "Data", "ClickToClaimToast", "Toast", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AndroidClickToClaimToastQuery implements InterfaceC46510y0<Data> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String OPERATION_ID = "dda3e425b6e0cdcf6f154a0352dda948332d3b2cf5d8ea1cfe12e7945942d33a";

    @NotNull
    public static final String OPERATION_NAME = "androidClickToClaimToast";

    @NotNull
    private final ContextInput context;

    @NotNull
    private final String offerCode;

    /* compiled from: AndroidClickToClaimToastQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/AndroidClickToClaimToastQuery$ClickToClaimToast;", "", "toast", "Lcom/expedia/bookings/apollographql/AndroidClickToClaimToastQuery$Toast;", "<init>", "(Lcom/expedia/bookings/apollographql/AndroidClickToClaimToastQuery$Toast;)V", "getToast", "()Lcom/expedia/bookings/apollographql/AndroidClickToClaimToastQuery$Toast;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ClickToClaimToast {

        @NotNull
        private final Toast toast;

        public ClickToClaimToast(@NotNull Toast toast) {
            Intrinsics.checkNotNullParameter(toast, "toast");
            this.toast = toast;
        }

        public static /* synthetic */ ClickToClaimToast copy$default(ClickToClaimToast clickToClaimToast, Toast toast, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                toast = clickToClaimToast.toast;
            }
            return clickToClaimToast.copy(toast);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Toast getToast() {
            return this.toast;
        }

        @NotNull
        public final ClickToClaimToast copy(@NotNull Toast toast) {
            Intrinsics.checkNotNullParameter(toast, "toast");
            return new ClickToClaimToast(toast);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ClickToClaimToast) && Intrinsics.m123810e(this.toast, ((ClickToClaimToast) other).toast);
        }

        @NotNull
        public final Toast getToast() {
            return this.toast;
        }

        public int hashCode() {
            return this.toast.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickToClaimToast(toast=" + this.toast + ")";
        }
    }

    /* compiled from: AndroidClickToClaimToastQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/AndroidClickToClaimToastQuery$Companion;", "", "<init>", "()V", "OPERATION_ID", "", "OPERATION_DOCUMENT", "getOPERATION_DOCUMENT", "()Ljava/lang/String;", "OPERATION_NAME", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getOPERATION_DOCUMENT() {
            return "query androidClickToClaimToast($context: ContextInput!, $offerCode: String!) { clickToClaimToast(context: $context, offerCode: $offerCode) { toast { text } } }";
        }

        private Companion() {
        }
    }

    /* compiled from: AndroidClickToClaimToastQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/AndroidClickToClaimToastQuery$Data;", "Lma/y0$a;", "Lcom/expedia/bookings/apollographql/AndroidClickToClaimToastQuery$ClickToClaimToast;", "clickToClaimToast", "<init>", "(Lcom/expedia/bookings/apollographql/AndroidClickToClaimToastQuery$ClickToClaimToast;)V", "component1", "()Lcom/expedia/bookings/apollographql/AndroidClickToClaimToastQuery$ClickToClaimToast;", "copy", "(Lcom/expedia/bookings/apollographql/AndroidClickToClaimToastQuery$ClickToClaimToast;)Lcom/expedia/bookings/apollographql/AndroidClickToClaimToastQuery$Data;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/AndroidClickToClaimToastQuery$ClickToClaimToast;", "getClickToClaimToast", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Data implements InterfaceC46510y0.a {
        private final ClickToClaimToast clickToClaimToast;

        public Data(ClickToClaimToast clickToClaimToast) {
            this.clickToClaimToast = clickToClaimToast;
        }

        public static /* synthetic */ Data copy$default(Data data, ClickToClaimToast clickToClaimToast, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                clickToClaimToast = data.clickToClaimToast;
            }
            return data.copy(clickToClaimToast);
        }

        /* renamed from: component1, reason: from getter */
        public final ClickToClaimToast getClickToClaimToast() {
            return this.clickToClaimToast;
        }

        @NotNull
        public final Data copy(ClickToClaimToast clickToClaimToast) {
            return new Data(clickToClaimToast);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.clickToClaimToast, ((Data) other).clickToClaimToast);
        }

        public final ClickToClaimToast getClickToClaimToast() {
            return this.clickToClaimToast;
        }

        public int hashCode() {
            ClickToClaimToast clickToClaimToast = this.clickToClaimToast;
            if (clickToClaimToast == null) {
                return 0;
            }
            return clickToClaimToast.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(clickToClaimToast=" + this.clickToClaimToast + ")";
        }
    }

    /* compiled from: AndroidClickToClaimToastQuery.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/AndroidClickToClaimToastQuery$Toast;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Toast {

        @NotNull
        private final String text;

        public Toast(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public static /* synthetic */ Toast copy$default(Toast toast, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = toast.text;
            }
            return toast.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final Toast copy(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Toast(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Toast) && Intrinsics.m123810e(this.text, ((Toast) other).text);
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toast(text=" + this.text + ")";
        }
    }

    public AndroidClickToClaimToastQuery(@NotNull ContextInput context, @NotNull String offerCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(offerCode, "offerCode");
        this.context = context;
        this.offerCode = offerCode;
    }

    public static /* synthetic */ AndroidClickToClaimToastQuery copy$default(AndroidClickToClaimToastQuery androidClickToClaimToastQuery, ContextInput contextInput, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contextInput = androidClickToClaimToastQuery.context;
        }
        if ((i14 & 2) != 0) {
            str = androidClickToClaimToastQuery.offerCode;
        }
        return androidClickToClaimToastQuery.copy(contextInput, str);
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(AndroidClickToClaimToastQuery_ResponseAdapter.Data.INSTANCE, false, 1, null);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getOfferCode() {
        return this.offerCode;
    }

    @NotNull
    public final AndroidClickToClaimToastQuery copy(@NotNull ContextInput context, @NotNull String offerCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(offerCode, "offerCode");
        return new AndroidClickToClaimToastQuery(context, offerCode);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.getOPERATION_DOCUMENT();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidClickToClaimToastQuery)) {
            return false;
        }
        AndroidClickToClaimToastQuery androidClickToClaimToastQuery = (AndroidClickToClaimToastQuery) other;
        return Intrinsics.m123810e(this.context, androidClickToClaimToastQuery.context) && Intrinsics.m123810e(this.offerCode, androidClickToClaimToastQuery.offerCode);
    }

    @NotNull
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    public final String getOfferCode() {
        return this.offerCode;
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.offerCode.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return OPERATION_ID;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return OPERATION_NAME;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", Query.INSTANCE.getType()).m146486e(AndroidClickToClaimToastQuerySelections.INSTANCE.get__root()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AndroidClickToClaimToastQuery_VariablesAdapter.INSTANCE.serializeVariables(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidClickToClaimToastQuery(context=" + this.context + ", offerCode=" + this.offerCode + ")";
    }
}

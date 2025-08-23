package com.expedia.bookings.customerfirst.model;

import android.content.Context;
import com.expedia.bookings.C9869R;
import com.expedia.creditcard.CreditCardDestination;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CustomerFirstSupportModel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B1\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/customerfirst/model/CustomerFirstSupportModel;", "", "nameResId", "", "titleResId", "uriResId", "packageNameResId", "iconResId", "<init>", "(Ljava/lang/String;IIIIII)V", "getNameResId", "()I", "getTitleResId", "getUriResId", "getPackageNameResId", "getIconResId", "TWITTER", "FACEBOOK", "PHONE_CALL", "HELP_TOPICS", "getCustomerSupportContDescString", "", "context", "Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CustomerFirstSupportModel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CustomerFirstSupportModel[] $VALUES;
    public static final CustomerFirstSupportModel HELP_TOPICS;
    public static final CustomerFirstSupportModel PHONE_CALL;
    private final int iconResId;
    private final int nameResId;
    private final int packageNameResId;
    private final int titleResId;
    private final int uriResId;
    public static final CustomerFirstSupportModel TWITTER = new CustomerFirstSupportModel("TWITTER", 0, C9869R.string.twitter, C9869R.string.customer_first_connect_with_twitter, C9869R.string.customer_first_twitter_uri, C9869R.string.twitter_package_name, C9869R.drawable.ic_twitter);
    public static final CustomerFirstSupportModel FACEBOOK = new CustomerFirstSupportModel("FACEBOOK", 1, C9869R.string.facebook_messenger, C9869R.string.customer_first_connect_with_fb, C9869R.string.customer_first_facebook_messenger_uri, C9869R.string.facebook_messenger_package_name, C9869R.drawable.ic_facebook);

    private static final /* synthetic */ CustomerFirstSupportModel[] $values() {
        return new CustomerFirstSupportModel[]{TWITTER, FACEBOOK, PHONE_CALL, HELP_TOPICS};
    }

    static {
        int i14 = C9869R.string.customer_first_phone_number;
        PHONE_CALL = new CustomerFirstSupportModel("PHONE_CALL", 2, 0, i14, i14, 0, C9869R.drawable.ic_customer_first_phone);
        HELP_TOPICS = new CustomerFirstSupportModel("HELP_TOPICS", 3, 0, C9869R.string.customer_first_help_topics, C9869R.string.customer_first_help_topics_url, 0, C9869R.drawable.ic_help);
        CustomerFirstSupportModel[] customerFirstSupportModelArr$values = $values();
        $VALUES = customerFirstSupportModelArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(customerFirstSupportModelArr$values);
    }

    private CustomerFirstSupportModel(String str, int i14, int i15, int i16, int i17, int i18, int i19) {
        this.nameResId = i15;
        this.titleResId = i16;
        this.uriResId = i17;
        this.packageNameResId = i18;
        this.iconResId = i19;
    }

    @NotNull
    public static EnumEntries<CustomerFirstSupportModel> getEntries() {
        return $ENTRIES;
    }

    public static CustomerFirstSupportModel valueOf(String str) {
        return (CustomerFirstSupportModel) Enum.valueOf(CustomerFirstSupportModel.class, str);
    }

    public static CustomerFirstSupportModel[] values() {
        return (CustomerFirstSupportModel[]) $VALUES.clone();
    }

    @NotNull
    public final String getCustomerSupportContDescString(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this == PHONE_CALL) {
            return C37921a.m113651c(context, C9869R.string.customer_first_phone_number_cont_desc_TEMPLATE).m113662l(CreditCardDestination.PHONE_NUMBER, context.getString(this.titleResId)).m113657b().toString();
        }
        String string = context.getString(this.titleResId);
        Intrinsics.m123812g(string);
        return string;
    }

    public final int getIconResId() {
        return this.iconResId;
    }

    public final int getNameResId() {
        return this.nameResId;
    }

    public final int getPackageNameResId() {
        return this.packageNameResId;
    }

    public final int getTitleResId() {
        return this.titleResId;
    }

    public final int getUriResId() {
        return this.uriResId;
    }
}

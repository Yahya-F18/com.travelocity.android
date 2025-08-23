package com.vacsdk.vacwebsocket.model;

import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66195b1;
import rw3.C66213f;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: CPCEEvent.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 E2\u00020\u0001:\u0002FEBµ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b\u0012\u001c\b\u0002\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u000f¢\u0006\u0004\b\u0011\u0010\u0012B³\u0001\b\u0017\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b\u0012\u001a\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u000f\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0011\u0010\u0017J(\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bHÇ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010!J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010!J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010!J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010!J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010!J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010!J\u001e\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b)\u0010*J\u001e\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b+\u0010*J$\u0010,\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u000fHÆ\u0003¢\u0006\u0004\b,\u0010-J¾\u0001\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b2\u001c\b\u0002\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u000fHÆ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b0\u0010!J\u0010\u00101\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b1\u00102J\u001a\u00105\u001a\u0002042\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b5\u00106R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00107\u001a\u0004\b8\u0010!R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00107\u001a\u0004\b9\u0010!R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u00107\u001a\u0004\b:\u0010!R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u00107\u001a\u0004\b;\u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u00107\u001a\u0004\b<\u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u00107\u001a\u0004\b=\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u00107\u001a\u0004\b>\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u00107\u001a\u0004\b?\u0010!R%\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010@\u001a\u0004\bA\u0010*R%\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010@\u001a\u0004\bB\u0010*R+\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010C\u001a\u0004\bD\u0010-¨\u0006G"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/User;", "", "", "emailAddress", "phoneNumber", "userName", "firstName", "lastName", "preferredName", "avatarUrl", "role", "", "userIds", C20314k.a.f69536h, "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "supportedChannels", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/ArrayList;)V", "", "seen1", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/ArrayList;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/vacsdk/vacwebsocket/model/User;Lqw3/d;Lpw3/f;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "()Ljava/util/Map;", "component10", "component11", "()Ljava/util/ArrayList;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/ArrayList;)Lcom/vacsdk/vacwebsocket/model/User;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEmailAddress", "getPhoneNumber", "getUserName", "getFirstName", "getLastName", "getPreferredName", "getAvatarUrl", "getRole", "Ljava/util/Map;", "getUserIds", "getAttributes", "Ljava/util/ArrayList;", "getSupportedChannels", "Companion", "$serializer", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes11.dex */
public final /* data */ class User {

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final Map<String, String> attributes;
    private final String avatarUrl;
    private final String emailAddress;
    private final String firstName;
    private final String lastName;
    private final String phoneNumber;
    private final String preferredName;
    private final String role;
    private final ArrayList<String> supportedChannels;
    private final Map<String, String> userIds;
    private final String userName;

    /* compiled from: CPCEEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/User$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/vacsdk/vacwebsocket/model/User;", "serializer", "()Lnw3/d;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC56343d<User> serializer() {
            return User$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    static {
        C66302x2 c66302x2 = C66302x2.f265857a;
        $childSerializers = new InterfaceC56343d[]{null, null, null, null, null, null, null, null, new C66195b1(c66302x2, c66302x2), new C66195b1(c66302x2, c66302x2), new C66213f(c66302x2)};
    }

    public User() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Map) null, (Map) null, (ArrayList) null, 2047, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ User copy$default(User user, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map map, Map map2, ArrayList arrayList, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = user.emailAddress;
        }
        if ((i14 & 2) != 0) {
            str2 = user.phoneNumber;
        }
        if ((i14 & 4) != 0) {
            str3 = user.userName;
        }
        if ((i14 & 8) != 0) {
            str4 = user.firstName;
        }
        if ((i14 & 16) != 0) {
            str5 = user.lastName;
        }
        if ((i14 & 32) != 0) {
            str6 = user.preferredName;
        }
        if ((i14 & 64) != 0) {
            str7 = user.avatarUrl;
        }
        if ((i14 & 128) != 0) {
            str8 = user.role;
        }
        if ((i14 & 256) != 0) {
            map = user.userIds;
        }
        if ((i14 & 512) != 0) {
            map2 = user.attributes;
        }
        if ((i14 & 1024) != 0) {
            arrayList = user.supportedChannels;
        }
        Map map3 = map2;
        ArrayList arrayList2 = arrayList;
        String str9 = str8;
        Map map4 = map;
        String str10 = str6;
        String str11 = str7;
        String str12 = str5;
        String str13 = str3;
        return user.copy(str, str2, str13, str4, str12, str10, str11, str9, map4, map3, arrayList2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(User self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        if (output.mo196960F(serialDesc, 0) || self.emailAddress != null) {
            output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.emailAddress);
        }
        if (output.mo196960F(serialDesc, 1) || self.phoneNumber != null) {
            output.mo196987z(serialDesc, 1, C66302x2.f265857a, self.phoneNumber);
        }
        if (output.mo196960F(serialDesc, 2) || self.userName != null) {
            output.mo196987z(serialDesc, 2, C66302x2.f265857a, self.userName);
        }
        if (output.mo196960F(serialDesc, 3) || self.firstName != null) {
            output.mo196987z(serialDesc, 3, C66302x2.f265857a, self.firstName);
        }
        if (output.mo196960F(serialDesc, 4) || self.lastName != null) {
            output.mo196987z(serialDesc, 4, C66302x2.f265857a, self.lastName);
        }
        if (output.mo196960F(serialDesc, 5) || self.preferredName != null) {
            output.mo196987z(serialDesc, 5, C66302x2.f265857a, self.preferredName);
        }
        if (output.mo196960F(serialDesc, 6) || self.avatarUrl != null) {
            output.mo196987z(serialDesc, 6, C66302x2.f265857a, self.avatarUrl);
        }
        if (output.mo196960F(serialDesc, 7) || self.role != null) {
            output.mo196987z(serialDesc, 7, C66302x2.f265857a, self.role);
        }
        if (output.mo196960F(serialDesc, 8) || self.userIds != null) {
            output.mo196987z(serialDesc, 8, interfaceC56343dArr[8], self.userIds);
        }
        if (output.mo196960F(serialDesc, 9) || self.attributes != null) {
            output.mo196987z(serialDesc, 9, interfaceC56343dArr[9], self.attributes);
        }
        if (!output.mo196960F(serialDesc, 10) && self.supportedChannels == null) {
            return;
        }
        output.mo196987z(serialDesc, 10, interfaceC56343dArr[10], self.supportedChannels);
    }

    /* renamed from: component1, reason: from getter */
    public final String getEmailAddress() {
        return this.emailAddress;
    }

    public final Map<String, String> component10() {
        return this.attributes;
    }

    public final ArrayList<String> component11() {
        return this.supportedChannels;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* renamed from: component3, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    /* renamed from: component4, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* renamed from: component5, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* renamed from: component6, reason: from getter */
    public final String getPreferredName() {
        return this.preferredName;
    }

    /* renamed from: component7, reason: from getter */
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    /* renamed from: component8, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    public final Map<String, String> component9() {
        return this.userIds;
    }

    @NotNull
    public final User copy(String emailAddress, String phoneNumber, String userName, String firstName, String lastName, String preferredName, String avatarUrl, String role, Map<String, String> userIds, Map<String, String> attributes, ArrayList<String> supportedChannels) {
        return new User(emailAddress, phoneNumber, userName, firstName, lastName, preferredName, avatarUrl, role, userIds, attributes, supportedChannels);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof User)) {
            return false;
        }
        User user = (User) other;
        return Intrinsics.m123810e(this.emailAddress, user.emailAddress) && Intrinsics.m123810e(this.phoneNumber, user.phoneNumber) && Intrinsics.m123810e(this.userName, user.userName) && Intrinsics.m123810e(this.firstName, user.firstName) && Intrinsics.m123810e(this.lastName, user.lastName) && Intrinsics.m123810e(this.preferredName, user.preferredName) && Intrinsics.m123810e(this.avatarUrl, user.avatarUrl) && Intrinsics.m123810e(this.role, user.role) && Intrinsics.m123810e(this.userIds, user.userIds) && Intrinsics.m123810e(this.attributes, user.attributes) && Intrinsics.m123810e(this.supportedChannels, user.supportedChannels);
    }

    public final Map<String, String> getAttributes() {
        return this.attributes;
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getEmailAddress() {
        return this.emailAddress;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getPreferredName() {
        return this.preferredName;
    }

    public final String getRole() {
        return this.role;
    }

    public final ArrayList<String> getSupportedChannels() {
        return this.supportedChannels;
    }

    public final Map<String, String> getUserIds() {
        return this.userIds;
    }

    public final String getUserName() {
        return this.userName;
    }

    public int hashCode() {
        String str = this.emailAddress;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.phoneNumber;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.userName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.firstName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.lastName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.preferredName;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.avatarUrl;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.role;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Map<String, String> map = this.userIds;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.attributes;
        int iHashCode10 = (iHashCode9 + (map2 == null ? 0 : map2.hashCode())) * 31;
        ArrayList<String> arrayList = this.supportedChannels;
        return iHashCode10 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "User(emailAddress=" + this.emailAddress + ", phoneNumber=" + this.phoneNumber + ", userName=" + this.userName + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", preferredName=" + this.preferredName + ", avatarUrl=" + this.avatarUrl + ", role=" + this.role + ", userIds=" + this.userIds + ", attributes=" + this.attributes + ", supportedChannels=" + this.supportedChannels + ')';
    }

    @Deprecated
    public /* synthetic */ User(int i14, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map map, Map map2, ArrayList arrayList, C66281s2 c66281s2) {
        if ((i14 & 1) == 0) {
            this.emailAddress = null;
        } else {
            this.emailAddress = str;
        }
        if ((i14 & 2) == 0) {
            this.phoneNumber = null;
        } else {
            this.phoneNumber = str2;
        }
        if ((i14 & 4) == 0) {
            this.userName = null;
        } else {
            this.userName = str3;
        }
        if ((i14 & 8) == 0) {
            this.firstName = null;
        } else {
            this.firstName = str4;
        }
        if ((i14 & 16) == 0) {
            this.lastName = null;
        } else {
            this.lastName = str5;
        }
        if ((i14 & 32) == 0) {
            this.preferredName = null;
        } else {
            this.preferredName = str6;
        }
        if ((i14 & 64) == 0) {
            this.avatarUrl = null;
        } else {
            this.avatarUrl = str7;
        }
        if ((i14 & 128) == 0) {
            this.role = null;
        } else {
            this.role = str8;
        }
        if ((i14 & 256) == 0) {
            this.userIds = null;
        } else {
            this.userIds = map;
        }
        if ((i14 & 512) == 0) {
            this.attributes = null;
        } else {
            this.attributes = map2;
        }
        if ((i14 & 1024) == 0) {
            this.supportedChannels = null;
        } else {
            this.supportedChannels = arrayList;
        }
    }

    public User(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map<String, String> map, Map<String, String> map2, ArrayList<String> arrayList) {
        this.emailAddress = str;
        this.phoneNumber = str2;
        this.userName = str3;
        this.firstName = str4;
        this.lastName = str5;
        this.preferredName = str6;
        this.avatarUrl = str7;
        this.role = str8;
        this.userIds = map;
        this.attributes = map2;
        this.supportedChannels = arrayList;
    }

    public /* synthetic */ User(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map map, Map map2, ArrayList arrayList, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : str5, (i14 & 32) != 0 ? null : str6, (i14 & 64) != 0 ? null : str7, (i14 & 128) != 0 ? null : str8, (i14 & 256) != 0 ? null : map, (i14 & 512) != 0 ? null : map2, (i14 & 1024) != 0 ? null : arrayList);
    }
}

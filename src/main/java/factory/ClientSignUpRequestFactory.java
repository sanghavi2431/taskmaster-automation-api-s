package factory;

import requestModel.ClientSignUpRequest;

public final class ClientSignUpRequestFactory {

    private ClientSignUpRequestFactory() {}

    public static ClientSignUpRequest create(
            int clientUserId,
            int clientTypeId,
            String mobile,
            String pincode,
            String roleId,
            boolean facilityCreation
    ) {

        ClientSignUpRequest req = new ClientSignUpRequest();

        req.setClientUserId(clientUserId);
        req.setClientTypeId(clientTypeId);
        req.setMobile(mobile);
        req.setPincode(pincode);   // can be null
        req.setRoleId(roleId);     // can be null
        req.setFacilityCreation(facilityCreation);

        return req;
    }
}
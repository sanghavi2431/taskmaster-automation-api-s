package factory;

import requestModel.GetFacilitiesRequest;

public final class GetFacilitiesRequestFactory {

    private GetFacilitiesRequestFactory() {}

    public static GetFacilitiesRequest create(int clientId, int isAll) {

        GetFacilitiesRequest req = new GetFacilitiesRequest();

        req.setClientId(clientId);
        req.setIsAll(isAll);

        return req;
    }
}